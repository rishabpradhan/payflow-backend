package com.infrastructure.repository;

import com.domain.enums.Roles;
import com.infrastructure.entity.RolesDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RolesDetailsRepository extends JpaRepository<RolesDetails , Long> {

    @Query("SELECT rd FROM RolesDetails rd")
    Optional<RolesDetails> findPermissionByCode(String code);

    Optional<RolesDetails> findByName(Roles roles);
}
