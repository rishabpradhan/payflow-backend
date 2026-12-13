package com.application.service;

import com.application.dto.requestDto.GenericLedgerRequestDto;

import java.util.List;

public interface LedgerServiceReport {

    void createLedgerReport(List<GenericLedgerRequestDto> dtos, String currentUser);

    void ledgerReport(GenericLedgerRequestDto dto, String currentUser);
}
