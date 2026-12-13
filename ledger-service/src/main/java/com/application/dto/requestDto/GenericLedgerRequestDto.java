package com.application.dto.requestDto;

import com.domain.enums.ActivityAction;
import com.domain.enums.LedgerModules;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GenericLedgerRequestDto {

    private LedgerModules module;
    private JsonNode oldData;
    private JsonNode newData;
    private String remarks;
    private ActivityAction activityAction;
    private String ipaddress;

}
