package com.application.usecases;

import com.domain.enums.Permissions;
import com.domain.enums.Roles;
import com.infrastructure.repository.RolesDetailsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PermissionService {

    private final RolesDetailsRepository rolesDetailsRepository;

    public Set<String> getPermissions(String code){
        return rolesDetailsRepository.findPermissionByCode(code)
                .stream()
                .flatMap(r -> r.getPermissions().stream().map(Permissions::getCode))
                .collect(Collectors.toSet());

    }
}
