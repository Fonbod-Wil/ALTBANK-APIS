package org.altbankapi.k48.cheque.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.cheque.dto.request.ChequeOppositionFilter;
import org.altbankapi.k48.cheque.dto.response.ChequeOppositionDto;
import org.altbankapi.k48.cheque.mapper.ChequeMapper;
import org.altbankapi.k48.cheque.repository.ChequeOppositionViewRepository;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Cheque oppositions (stop payments), read from the VUE_CHEQUE_OPP view. */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ChequeOppositionService {

    private final ChequeOppositionViewRepository oppositions;

    /** Filtered, paged opposition list (branch, account, opposition type; all optional). */
    public PageResponse<ChequeOppositionDto> searchOppositions(ChequeOppositionFilter filter, Pageable pageable) {
        return PageResponse.of(oppositions.search(filter, pageable), ChequeMapper::toChequeOppositionDto);
    }

    /** Oppositions registered on one cheque (number and bank code). */
    public List<ChequeOppositionDto> getChequeOppositions(String chequeNumber, String bankCode) {
        return oppositions.findByCheque(Keys.require(chequeNumber, "chequeNumber"), Keys.require(bankCode, "bankCode"))
                .stream().map(ChequeMapper::toChequeOppositionDto).toList();
    }
}
