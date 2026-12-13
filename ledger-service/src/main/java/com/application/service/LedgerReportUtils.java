package com.application.service;

import com.application.dto.requestDto.GenericLedgerRequestDto;
import com.common_utils.JsonAndXmlUtils;
import com.domain.enums.ActivityAction;
import com.domain.enums.LedgerModules;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Component;

@Component
public class LedgerReportUtils {

    public GenericLedgerRequestDto create(
        LedgerModules modules,
        ActivityAction action,
        JsonNode oldData,
        JsonNode newData,
        String remarks,
        String ipaddress

    ){
        return GenericLedgerRequestDto.builder()
                .module(modules)
                .activityAction(action)
                .oldData(JsonAndXmlUtils.JSON_XML_Utils.valueToTree(oldData))
                .newData(JsonAndXmlUtils.JSON_XML_Utils.valueToTree(newData))
                .remarks(remarks)
                .ipaddress(ipaddress)
                .build();
    }
}
