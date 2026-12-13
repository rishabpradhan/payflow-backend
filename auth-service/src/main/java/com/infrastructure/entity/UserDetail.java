package com.infrastructure.entity;

import com.common_utils.AbstractEntity;
import com.domain.enums.Roles;
import com.domain.enums.Status;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "user_details")
public class UserDetail extends AbstractEntity {

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "middle_name")
    private String middleName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "addressLine1", nullable = false)
    private String addressLine1;

    @Column(name = "addressLine2")
    private String addressLine2;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "phone_number1", nullable = false)
    private String phoneNumber1;

    @Column(name = "phone_number2")
    private String phoneNumber2;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(name = "mfa_enabled")
    private boolean mfaEnabled;

    @Column(name = "account_locked")
    private boolean accountLocked;

    @Column(name = "login_attempts")
    private int loginAttempts;

    @Column(name = "locked_until")
    private Instant lockedUntil;

    @Column(name = "password", nullable = false)
    private String hashedPassword;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
   private Set<RolesDetails> roles;
}
