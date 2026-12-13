package com.infrastructure.adapters;

import com.application.dto.requestDto.GenericLedgerRequestDto;
import com.application.dto.responseDto.ReportResponseDto;
import com.infrastructure.entities.LedgerDetail;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;


@Mapper(componentModel = "spring")
public interface LedgerReportMapper {

  LedgerDetail ledgerDetails(GenericLedgerRequestDto dto);


   List<ReportResponseDto> toResponseDto(List<LedgerDetail> detail);

   ReportResponseDto responseDto(LedgerDetail detail);
}
