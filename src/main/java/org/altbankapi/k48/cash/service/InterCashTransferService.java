package org.altbankapi.k48.cash.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.cash.dto.request.InterCashTransferFilter;
import org.altbankapi.k48.cash.dto.response.InterCashTransferDto;
import org.altbankapi.k48.cash.entity.id.InterCashTransferId;
import org.altbankapi.k48.cash.mapper.CashMapper;
import org.altbankapi.k48.cash.repository.InterCashTransferRepository;
import org.altbankapi.k48.cash.repository.spec.InterCashTransferSpecifications;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Transfers of cash between cash desks (TRANS_INTERCAISSE). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InterCashTransferService {

    private final InterCashTransferRepository transfers;

    /** One inter-cash transfer by reference and branch. */
    public InterCashTransferDto getTransfer(String reference, String branchCode) {
        InterCashTransferId id = new InterCashTransferId(
                Keys.require(reference, "reference"), Keys.require(branchCode, "branchCode"));
        return transfers.findById(id).map(CashMapper::toInterCashTransferDto).orElseThrow(() ->
                new ResourceNotFoundException("Inter-cash transfer", id.getRefTrans() + "/" + id.getCodage()));
    }

    /** Filtered, paged inter-cash transfers (branch, status, period; all optional). */
    public PageResponse<InterCashTransferDto> searchTransfers(InterCashTransferFilter filter, Pageable pageable) {
        return PageResponse.of(transfers.findAll(InterCashTransferSpecifications.from(filter), pageable),
                CashMapper::toInterCashTransferDto);
    }
}
