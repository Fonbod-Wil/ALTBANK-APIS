package org.altbankapi.k48.cheque.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.cheque.dto.request.ChequeRemittanceFilter;
import org.altbankapi.k48.cheque.dto.request.ReturnedChequeFilter;
import org.altbankapi.k48.cheque.dto.response.ChequeRemittanceDto;
import org.altbankapi.k48.cheque.dto.response.ReturnedChequeDto;
import org.altbankapi.k48.cheque.mapper.ChequeMapper;
import org.altbankapi.k48.cheque.repository.ChequeRemittanceViewRepository;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Cheque remittances and returned (unpaid) cheques, both read from the VUE_REMISECHQ view. */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ChequeRemittanceService {

    private final ChequeRemittanceViewRepository remittances;

    /** Filtered, paged remittance lines (branch, account, status, period; all optional). */
    public PageResponse<ChequeRemittanceDto> searchRemittances(ChequeRemittanceFilter filter, Pageable pageable) {
        return PageResponse.of(remittances.search(filter, pageable), ChequeMapper::toChequeRemittanceDto);
    }

    /** Filtered, paged returned cheques (branch, account, reason, period; all optional). */
    public PageResponse<ReturnedChequeDto> searchReturnedCheques(ReturnedChequeFilter filter, Pageable pageable) {
        return PageResponse.of(remittances.searchReturned(filter, pageable), ChequeMapper::toReturnedChequeDto);
    }

    /** All cheques of one remittance slip (bordereau) in one branch. */
    public List<ChequeRemittanceDto> getSlipCheques(String slipNumber, String branchCode) {
        return remittances.findByBordereau(Keys.require(slipNumber, "slipNumber"), Keys.require(branchCode, "branchCode"))
                .stream().map(ChequeMapper::toChequeRemittanceDto).toList();
    }
}
