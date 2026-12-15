package com.infrastructure.entity;

import com.common_utils.AbstractEntity;
import com.enums.AccountType;
import com.enums.VerificationStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "account_details")
public class WalletAccountDetails extends AbstractEntity {

    @Column(name = "account_holder_name")
    private String accountHolderName;

    @Column(name = "available_balance")
    private String availableBalance;

    @Column(name = "account_holder_number")
    private String accountHolderNumber;

    @Column(name = "account_type")
    @Enumerated(EnumType.STRING)
    private AccountType accountType;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private String status;

    @Column(name = "verification_status")
    @Enumerated(EnumType.STRING)
    private VerificationStatus verificationStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wallet_id")
    private WalletDetail wallet;

    @Column(name = "bank_code")
    private String bankCode;

    @Column(name = "masked_account_number")
    private String maskedAccountNumber;

    @Column(name = "linked_at")
    private LocalDateTime linkedAt;

    @Column(name = "unLinked_at")
    private LocalDateTime unlinkedAt;

}
