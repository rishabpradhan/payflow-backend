package com.infrastructure.security;

import com.application.usecases.PermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
@RequiredArgsConstructor
public class CustomerJwtConverter implements Converter<Jwt, AbstractAuthenticationToken>{

    private final PermissionService permissionService;

    @Override
    public AbstractAuthenticationToken convert(Jwt source) {

        Set<GrantedAuthority> authorities = new HashSet<>();

        //extract scopes
        Optional.ofNullable(source.getClaimAsStringList("scope"))
                .orElse(List.of())
                .forEach(s -> authorities.add( new SimpleGrantedAuthority("SCOPE_" + s)));

        // extract roles
        Optional.ofNullable(source.getClaimAsStringList("roles"))
                .orElse(List.of())
                .forEach(s -> authorities.add(new SimpleGrantedAuthority("ROLES_" + s)));

        //load permission
        permissionService.getPermissions(source.getSubject())
                .forEach(permission -> authorities.add(new SimpleGrantedAuthority(permission)));

        return new JwtAuthenticationToken(
                source,
                authorities,
                Objects.requireNonNull(source.getSubject())
        );

    }
}
