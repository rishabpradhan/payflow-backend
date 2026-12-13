package com.infrastructure.entities;

import com.common_utils.AbstractEntity;
import com.domain.enums.ActivityAction;
import com.domain.enums.LedgerModules;
import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@RequiredArgsConstructor
@Getter
@Setter
@Table(name = "ledger_details")
public class LedgerDetail extends AbstractEntity {

    @Column(name = "module")
    @Enumerated(EnumType.STRING)
    private LedgerModules module;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "old_data")
    private JsonNode oldData;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "new_data")
    private JsonNode newData;

    @Column(name = "ip_address")
    private String ipAddress;

    @Column(name = "action")
    @Enumerated(EnumType.STRING)
    private ActivityAction activityAction;

    @Column(name = "remarks")
    private String remarks;



}
