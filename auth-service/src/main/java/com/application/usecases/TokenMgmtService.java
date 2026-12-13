package com.application.usecases;

import com.domain.enums.Permissions;
import com.domain.enums.Roles;
import com.infrastructure.entity.RolesDetails;
import com.infrastructure.entity.UserDetail;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TokenMgmtService {

    @Value("${JWT_SECRET_PASSWORD}")
    private String secretKey;

    @Value("${ACCESS_TOKEN_TIME}")
    private String accessTokenTime;

    @Value("${REFRESH_TOKEN_TIME}")
    private String refreshTokenTime;


    private static final String issuer = "project";
    private static final String access_token = "accessToken";
    private static final String refresh_token = "refreshToken";

    private SecretKey getKey(){
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }
    public record TokenPair(String accessToken, String refreshToken ){
    }

   public TokenPair issueTokens(UserDetail detail){
        String accessToken = issueAccessToken(detail);
        String refreshToken = issueRefreshToken(detail);

        return new TokenPair(accessToken, refreshToken);

   }

   public String issueAccessToken(UserDetail userDetail){

        // issue access token
       Instant now = Instant.now();

       Map<String, Object> claims = new HashMap<>();

       List<Roles> roles = userDetail.getRoles().stream()
               .map(RolesDetails::getName)
               .toList();

       claims.put("roles", roles);

       // extract permission
       Set<String> permissions = userDetail.getRoles().stream()
               .flatMap(f -> f.getPermissions().stream().map(Permissions::getCode)).collect(Collectors.toSet());

       claims.put("permission", permissions);

        return Jwts.builder()
                .issuer(issuer)
                .subject(userDetail.getEmail())
                .id(UUID.randomUUID().toString())
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plusSeconds(Long.parseLong(accessTokenTime))))
                .signWith(getKey())
                .claims(claims)
                .compact();

   }

   public String issueRefreshToken(UserDetail userDetail){

        Instant now = Instant.now();

        return Jwts.builder()
                .issuer(issuer)
                .subject(userDetail.getEmail())
                .id(UUID.randomUUID().toString())
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plusSeconds(Long.parseLong(refreshTokenTime))))
                .signWith(getKey())
                .compact();
   }

   // validate token
    public Jws<Claims> parseAndValidateToken(String token){
        Jws<Claims> jws = Jwts.parser()
                .verifyWith(getKey())
                .requireIssuer(issuer)
                .build()
                .parseSignedClaims(token);

        return jws;
    }

    // filter boolean validation token
    public boolean validateToken(String token){
            try {
                Jwts.parser()
                        .verifyWith(getKey())
                        .build()
                        .parseSignedClaims(token)
                        .getPayload()
                        .getSubject();
                return true;
            } catch (Exception e) {
                return false;
            }
    }

    public Claims validateAccessToken(String token ){
        Claims claims = parseAndValidateToken(token)
                .getPayload();
        if(!access_token.equals(claims.get("type"))){
            throw new JwtException("Excepted access token but got type: " + claims.get("type"));
        }
        return claims;
    }

    public Claims validateRefreshToken(String token){
        Claims claims = parseAndValidateToken(token)
                .getPayload();
        if(!refresh_token.equals(claims.get("type"))){
            throw new JwtException("Excepted refresh token but got type: " + claims.get("type"));
        }
        return claims;
    }

    public String extractEmail(String token){
        return Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();

    }
}
