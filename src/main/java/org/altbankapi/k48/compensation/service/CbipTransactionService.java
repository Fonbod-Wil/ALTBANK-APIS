package org.altbankapi.k48.compensation.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.compensation.dto.request.CBIPTransactionFilter;
import org.altbankapi.k48.compensation.dto.response.CBIPTransactionDto;
import org.altbankapi.k48.compensation.entity.CbipImport;
import org.altbankapi.k48.compensation.mapper.CompensationMapper;
import org.altbankapi.k48.compensation.repository.CbipImportDetailRepository;
import org.altbankapi.k48.compensation.repository.CbipImportRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/** CBIP file transactions (HISTO_CBIP_DETAIL), enriched with their import header (HISTO_CBIP). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CbipTransactionService {

    private final CbipImportDetailRepository importDetails;
    private final CbipImportRepository imports;

    /** Filtered, paged CBIP transactions (import, account, status, period; all optional). */
    public PageResponse<CBIPTransactionDto> searchTransactions(CBIPTransactionFilter filter, Pageable pageable) {
        Map<BigDecimal, CbipImport> headers = new HashMap<>();
        return PageResponse.of(importDetails.search(filter, pageable), row -> {
            CbipImport header = row.getNumeroImport() == null ? null
                    : headers.computeIfAbsent(row.getNumeroImport(), n -> imports.findById(n).orElse(null));
            return CompensationMapper.toCBIPTransactionDto(row, header);
        });
    }
}
