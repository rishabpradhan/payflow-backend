package com.entity;

import com.common_utils.AbstractEntity;
import com.enums.AccountType;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "account_details")
public class AccountDetails extends AbstractEntity {

    @Column(name = "account_holder_name")
    private String accountHolderName;

    @Column(name = "available_balance")
    private String availableBalance;

    @Column(name = "account_holder_number")
    private String accountHolderNumber;

    @Column(name = "account_type")
    @Enumerated(EnumType.STRING)
    private AccountType accountType;
}
