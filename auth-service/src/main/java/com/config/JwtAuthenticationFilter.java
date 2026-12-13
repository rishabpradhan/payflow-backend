package com.config;

import com.application.usecases.CustomUserDetailsService;
import com.application.usecases.JwtTokenRevocationService;
import com.application.usecases.TokenMgmtService;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.*;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final TokenMgmtService tokenMgmtService;
    private final CustomUserDetailsService userDetailsService;
    private static final String CORRELATION_HEADER = "X-CORRELATION-ID";
    private static final Set<String> PUBLIC_ENDPOINTS = Set.of("/api/v1/auth/signup", "/api/v1/auth/signin");
    private final JwtTokenRevocationService revocationService;

    private static final Logger log = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return PUBLIC_ENDPOINTS.contains(request.getServletPath());
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String correlationId = Optional.ofNullable(request.getHeader(CORRELATION_HEADER))
                .filter(f -> !f.isBlank())
                .orElseGet(() -> UUID.randomUUID().toString());
        MDC.put(CORRELATION_HEADER, correlationId);

        response.setHeader(CORRELATION_HEADER, correlationId);
        try{
            String header = request.getHeader(HttpHeaders.AUTHORIZATION);
            if(header != null && header.startsWith("Bearer ") && SecurityContextHolder.getContext().getAuthentication() == null){
                String token = header.substring(7);

               try{
                   if(tokenMgmtService.validateToken(token) && Boolean.FALSE.equals(revocationService.isRevoked(token))){
                        String email = tokenMgmtService.extractEmail(token);
                        UserDetails userDetails = userDetailsService.loadUserByUsername(email);
                        var auth = new UsernamePasswordAuthenticationToken(userDetails, null , userDetails.getAuthorities());
                        auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                        SecurityContextHolder.getContext().setAuthentication(auth);
                        log.debug("Authenticated user :{}", email);
                   }
               } catch (JwtException  | IllegalArgumentException e) {
                   log.warn("Invalid JWT:{}",e.getMessage());
                    SecurityContextHolder.clearContext();
                    writeError(response, "Invalid or expired token");
                   return;
               }

            }
            filterChain.doFilter(request, response);

        } finally {
            MDC.remove(CORRELATION_HEADER);
        }

    }
    private void writeError(HttpServletResponse response, String message) throws IOException{
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.getWriter().write(message);
    }
}