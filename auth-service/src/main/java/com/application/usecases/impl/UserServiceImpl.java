package com.application.usecases.impl;

import com.application.dto.requestDto.GenericLedgerRequestDto;
import com.application.dtos.requestDtos.UserSigninRequest;
import com.application.dtos.requestDtos.UserSignupRequest;
import com.application.dtos.responseDtos.TokenResponse;
import com.application.service.LedgerReportUtils;
import com.application.service.LedgerServiceReportImpl;
import com.application.usecases.JwtTokenRevocationService;
import com.application.usecases.TokenMgmtService;
import com.application.usecases.UserService;
import com.common_utils.APIResponse;
import com.common_utils.ClientIp;
import com.common_utils.InputFieldErrors;
import com.common_utils.JsonAndXmlUtils;
import com.domain.enums.ActivityAction;
import com.domain.enums.LedgerModules;
import com.domain.enums.Roles;
import com.domain.enums.Status;
import com.infrastructure.entity.WalletDetail;
import com.enums.BankAccountStatus;
import com.enums.Currency;
import com.enums.ResponseCode;
import com.enums.ResponseStatus;
import com.exceptions.BusinessExceptions;
import com.infrastructure.adapters.UserDetailMapperImpl;
import com.infrastructure.entity.RolesDetails;
import com.infrastructure.entity.UserDetail;
import com.infrastructure.repository.RolesDetailsRepository;
import com.infrastructure.repository.UserDetailRepository;
import com.infrastructure.security.Pbkdf2PasswordHasher;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.Errors;

import java.time.Duration;
import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserDetailRepository userDetailRepository;
    private final Pbkdf2PasswordHasher passwordHasher;
    private final TokenMgmtService tokenMgmtService;
    private final LedgerReportUtils ledgerReportUtils;
    private final LedgerServiceReportImpl ledgerServiceReport;
    private final UserDetailMapperImpl userDetailMapper;
    private final JwtTokenRevocationService tokenRevocationService;
    private final RolesDetailsRepository rolesDetailsRepository;

    private static final int MAX_ATTEMPTS = 3;

    @Override
    @Transactional(rollbackFor = {Exception.class, DataIntegrityViolationException.class, IllegalArgumentException.class})
    public ResponseEntity<APIResponse<Object>> createUser(UserSignupRequest request, Errors errors, HttpServletRequest servletRequest) {

        if(errors.hasErrors()){
            Map<String, List<InputFieldErrors>> fieldErrors = errors.getFieldErrors()
                    .stream()
                    .map(error -> new InputFieldErrors(error.getField(), error.getDefaultMessage()))
                    .collect(Collectors.groupingBy(InputFieldErrors::getField));

            return ResponseEntity.badRequest().body(APIResponse.apiResponse(ResponseCode.BAD_REQUEST.getCode(), ResponseStatus.FAILED.getCode(), "Invalid parameters", fieldErrors));
        }
            String ips = ClientIp.getIp();
            // make FOO@GMAIL.COM similar to foo@gmail.com
            String email = request.getEmail().trim().toLowerCase(Locale.ROOT);

            boolean userExists = userDetailRepository.existsByEmail(email);

            if(userExists){
                return new ResponseEntity<>(APIResponse.apiResponse(ResponseCode.CONFLICT.getCode(), ResponseStatus.FAILED.getCode(), "Invalid email or password", Collections.emptyList()), HttpStatus.CONFLICT);
            }
            RolesDetails defaultRoles = rolesDetailsRepository.findByName(Roles.USER)
                    .orElseThrow(() -> new IllegalStateException("Roles not found"));
            //TODO: allow user for mfa based registration
            try{

                UserDetail userDetail = userDetailMapper.toUserDetail(request);
                userDetail.setHashedPassword(passwordHasher.hashPassword(request.getPassword()));
                userDetail.setStatus(Status.ACTIVE);
                userDetail.setMfaEnabled(false);
                userDetail.setRoles(Set.of(defaultRoles));
                userDetailRepository.save(userDetail);

                var tokenPair = tokenMgmtService.issueTokens(userDetail);
                TokenResponse tokenResponse = new TokenResponse(tokenPair.accessToken(), tokenPair.refreshToken() );
                WalletDetail walletDetail = new WalletDetail();
                walletDetail.setAmount(null);
                walletDetail.setCurrency(Currency.NPR);
                walletDetail.setBankAccountStatus(BankAccountStatus.UNLINKED);
                walletDetail.setUserDetail(userDetail);

                GenericLedgerRequestDto genericLedgerRequestDto = ledgerReportUtils.create(
                        LedgerModules.AUTH_SERVICE,
                        ActivityAction.CREATE,
                        null,
                        JsonAndXmlUtils.JSON_XML_Utils.valueToTree(userDetailMapper.toDto(userDetail)),
                        "User creation",
                        ips
                );

                ledgerServiceReport.ledgerReport(genericLedgerRequestDto, servletRequest.getRemoteUser());

                return new ResponseEntity<>(APIResponse.apiResponse(ResponseCode.CREATED.getCode(), ResponseStatus.SUCCESS.getCode(), "Your account has been created Successfully", tokenResponse), HttpStatus.CREATED);

            } catch (Exception e) {
                log.error("Failed to create user :{}", e.getMessage());
                throw new BusinessExceptions.GeneralException("Failed to create user");
            }
    }

    @Override
    public ResponseEntity<APIResponse<Object>> loginUser(UserSigninRequest request, Errors errors, HttpServletRequest servletRequest) {

        // for case and type safety
        String email = request.getEmail().toLowerCase(Locale.ROOT);

        UserDetail userDetail = userDetailRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found"));

        if(Boolean.TRUE.equals(userDetail.isAccountLocked())){
            return new ResponseEntity<>(APIResponse.apiResponse(ResponseCode.FORBIDDEN.getCode(), ResponseStatus.FAILED.getCode(), "Account Locked", Collections.emptyList()), HttpStatus.FORBIDDEN);
        }
        //TODO: need mfa part as well
        try{
            boolean matchedPassword = passwordHasher.matchesPassword(request.getPassword(), userDetail.getHashedPassword() );
            if(!matchedPassword){
                registerFailAttempts(userDetail);
                return new ResponseEntity<>(APIResponse.apiResponse(ResponseCode.UNAUTHORIZED.getCode(), ResponseStatus.FAILED.getCode(), "Please try again after 10 minutes", Collections.emptyList()), HttpStatus.UNAUTHORIZED);
            }

            userDetail.setAccountLocked(false);
            userDetail.setLoginAttempts(0);
            userDetail.setLockedUntil(null);

            var issueTokenPair  = tokenMgmtService.issueTokens(userDetail);
            TokenResponse tokenResponse = new TokenResponse(issueTokenPair.accessToken(), issueTokenPair.refreshToken());

            return new ResponseEntity<>(APIResponse.apiResponse(ResponseCode.SUCCESS.getCode(), ResponseStatus.SUCCESS.getCode(), "User login successfully", tokenResponse),HttpStatus.OK);
        } catch (Exception e) {
            log.error("Failed to login :{}",e.getMessage());
            return new ResponseEntity<>(APIResponse.apiResponse(ResponseCode.NOT_FOUND.getCode(), ResponseStatus.FAILED.getCode(), "Failed to login", Collections.emptyList()),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity<APIResponse<Object>> generateRefreshToken(String refreshCookie) {

        if(Objects.isNull(refreshCookie)){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        Claims claims;
        try{
            claims = tokenMgmtService.validateRefreshToken(refreshCookie);

        } catch (JwtException e) {
            log.error("failed to validate refresh token :{}",e.getMessage());
             return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        Long userId = claims.get("userId", Long.class );
        UserDetail userDetail = userDetailRepository.getReferenceById(userId);
        String accessToken = tokenMgmtService.issueAccessToken(userDetail);

        return new ResponseEntity<>(APIResponse.apiResponse(ResponseCode.SUCCESS.getCode(), ResponseStatus.SUCCESS.getCode(), "access token generated through refresh token", accessToken),HttpStatus.OK);
    }

    @Override
    public ResponseEntity<APIResponse<Object>> logout(String refreshCookie, HttpServletRequest request, HttpServletResponse response) {

        // retrieves current authenticated user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if(authentication != null && authentication.isAuthenticated()){
            new SecurityContextLogoutHandler().logout(request, response, authentication);

            String authHeader = request.getHeader("Authorization");
            String accessToken = (authHeader != null && authHeader.startsWith("Bearer ")) ? authHeader.substring(7) : null;
            try{

                if(refreshCookie != null){
                    Claims claims = tokenMgmtService.validateAccessToken(refreshCookie);
                    tokenRevocationService.revokeToken(claims.getId(), claims.getExpiration().toInstant());
                    clearRefreshCookie(response);
                }
                if(accessToken != null){
                    Claims claims = tokenMgmtService.validateAccessToken(accessToken);
                    tokenRevocationService.revokeToken(claims.getId(), claims.getExpiration().toInstant());
                }

                return new ResponseEntity<>(APIResponse.apiResponse(ResponseCode.SUCCESS.getCode(), ResponseStatus.SUCCESS.getCode(), "logout sucessfull", Collections.emptyList()),HttpStatus.OK);
            } catch (Exception e) {
                throw new BusinessExceptions.GeneralException("Failed to logout" + e );
            }
        }
        return new ResponseEntity<>(APIResponse.apiResponse(ResponseCode.INTERNAL_SERVER_ERROR.getCode(), ResponseStatus.FAILED.getCode(), "Failed to logout", Collections.emptyList() ), HttpStatus.INTERNAL_SERVER_ERROR);

    }

    private void registerFailAttempts(UserDetail userDetail) {
        int attempts = userDetail.getLoginAttempts() + 1;
        if (attempts >= MAX_ATTEMPTS) {
            userDetail.setLockedUntil(Instant.now().plus(Duration.ofMinutes(10)));
        }
        userDetailRepository.save(userDetail);
    }

    private void clearRefreshCookie(HttpServletResponse response){
        ResponseCookie cookie = ResponseCookie.from("refreshToken")
                .secure(true)
                .sameSite("Strict")
                .httpOnly(true)
                .path("/")
                .maxAge(0)
                .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }
}
