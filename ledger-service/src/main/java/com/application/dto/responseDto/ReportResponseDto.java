package com.application.dto.responseDto;


import com.domain.enums.ActivityAction;
import com.domain.enums.LedgerModules;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ReportResponseDto {

    private Long id;
    private LedgerModules module;
    private ActivityAction activityAction;
    private JsonNode oldData;
    private JsonNode newData;
    private String remarks;
    private String createdBy;
    private String lastModifiedBy;
    private LocalDateTime createdAt;
    private LocalDateTime lastModifiedAt;

}
