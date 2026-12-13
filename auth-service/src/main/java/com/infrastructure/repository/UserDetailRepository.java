package com.infrastructure.repository;

import com.infrastructure.entity.UserDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserDetailRepository extends JpaRepository<UserDetail, Long> {

    Optional<UserDetail> findByEmail(String email);

    boolean existsByEmail(String email);
}
