package org.altbankapi.k48.transfer.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.transfer.dto.request.CompensableTransferFilter;
import org.altbankapi.k48.transfer.dto.response.CompensableTransferDto;
import org.altbankapi.k48.transfer.mapper.TransferMapper;
import org.altbankapi.k48.transfer.repository.CompensableTransferViewRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Transfers eligible for clearing (VUE_VIRCOMPENSABLE). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CompensableTransferService {

    private final CompensableTransferViewRepository view;

    /** Filtered, paged list of transfers that can be cleared (branch, operation type, date range). */
    public PageResponse<CompensableTransferDto> searchCompensableTransfers(CompensableTransferFilter filter, Pageable pageable) {
        return PageResponse.of(view.search(filter, pageable), TransferMapper::toCompensableTransferDto);
    }
}
