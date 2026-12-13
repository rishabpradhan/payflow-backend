package com.application.service;

import com.application.dto.responseDto.ReportResponseDto;
import com.common_utils.JsonAndXmlUtils;
import com.application.dto.requestDto.GenericLedgerRequestDto;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.infrastructure.adapters.LedgerReportMapper;
import com.infrastructure.entities.LedgerDetail;
import com.infrastructure.repository.LegerDetailsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Component
@Slf4j
@RequiredArgsConstructor
public class LedgerServiceReportImpl implements LedgerServiceReport {

    private final LegerDetailsRepository ledgerDetailsRepository;

    @Async("taskExecutor")
    @Override
    public void createLedgerReport(List<GenericLedgerRequestDto> dtos, String currentUser) {
        if (dtos == null || dtos.isEmpty()) {
            log.warn("No details found for ledger report");
        }

        List<LedgerDetail> ledgerDetails = new ArrayList<>(Objects.requireNonNull(dtos).size());
        for (GenericLedgerRequestDto requestDto : dtos) {
            LedgerDetail detail = new LedgerDetail();
            detail.setModule(requestDto.getModule());
            detail.setRemarks(requestDto.getRemarks());
            detail.setOldData(requestDto.getOldData());
            detail.setNewData(requestDto.getNewData());
            detail.setIpAddress(requestDto.getIpaddress());
            detail.setActivityAction(requestDto.getActivityAction());
            detail.setCreatedBy(currentUser);
        }
        ledgerDetailsRepository.saveAll(ledgerDetails);

    }

    @Async("taskExecutor")
    @Override
    public void ledgerReport(GenericLedgerRequestDto dto, String currentUser) {

        LedgerDetail ledgerDetail = new LedgerDetail();
        ledgerDetail.setRemarks(dto.getRemarks());
        ledgerDetail.setModule(dto.getModule());
        ledgerDetail.setNewData(dto.getNewData());
        ledgerDetail.setOldData(dto.getOldData());
        ledgerDetail.setIpAddress(dto.getIpaddress());
        ledgerDetail.setActivityAction(dto.getActivityAction());
        ledgerDetail.setCreatedBy(currentUser);

        ledgerDetailsRepository.save(ledgerDetail);

    }
}
