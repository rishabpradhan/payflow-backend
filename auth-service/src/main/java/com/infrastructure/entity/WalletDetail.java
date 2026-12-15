package com.infrastructure.entity;

import com.common_utils.AbstractEntity;
import com.enums.BankAccountStatus;
import com.enums.Currency;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "wallet_details")
public class WalletDetail extends AbstractEntity {

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user")
    private UserDetail userDetail;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private BankAccountStatus bankAccountStatus;

    @Column(name = "amount")
    private String amount;

    @Column(name = "currency")
    @Enumerated(EnumType.STRING)
    private Currency currency;
}
