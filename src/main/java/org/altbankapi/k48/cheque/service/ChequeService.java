package org.altbankapi.k48.cheque.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.cheque.dto.request.ChequeFilter;
import org.altbankapi.k48.cheque.dto.response.ChequeDto;
import org.altbankapi.k48.cheque.entity.Cheque;
import org.altbankapi.k48.cheque.entity.id.ChequeId;
import org.altbankapi.k48.cheque.mapper.ChequeMapper;
import org.altbankapi.k48.cheque.repository.ChequeRepository;
import org.altbankapi.k48.cheque.repository.spec.ChequeSpecifications;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Read use cases on individual cheques (CHEQUE). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ChequeService {

    private final ChequeRepository cheques;

    /** One cheque by cheque number and bank code. */
    public ChequeDto getCheque(String chequeNumber, String bankCode) {
        ChequeId id = new ChequeId(Keys.require(chequeNumber, "chequeNumber"), Keys.require(bankCode, "bankCode"));
        Cheque cheque = cheques.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Cheque", id.getNumchq() + "/" + id.getCodbnk()));
        return ChequeMapper.toChequeDto(cheque);
    }

    /** Filtered, paged cheque list (branch, account, currency, status, bank; all optional). */
    public PageResponse<ChequeDto> searchCheques(ChequeFilter filter, Pageable pageable) {
        return PageResponse.of(cheques.findAll(ChequeSpecifications.from(filter), pageable), ChequeMapper::toChequeDto);
    }

    /** Every cheque carrying this number (one per issuing bank). */
    public List<ChequeDto> getChequesByNumber(String chequeNumber) {
        return cheques.findByNumchq(Keys.require(chequeNumber, "chequeNumber")).stream().map(ChequeMapper::toChequeDto).toList();
    }

    /** Cheques of one cheque book, ordered by cheque number. */
    public List<ChequeDto> getChequesOfBook(String chequeBookReference) {
        return cheques.findByRefchrOrderByNumchqAsc(Keys.require(chequeBookReference, "chequeBookReference"))
                .stream().map(ChequeMapper::toChequeDto).toList();
    }

    /** Cheques drawn on one account (CHEQUE.NUMCPTECHQ), paged. */
    public PageResponse<ChequeDto> getAccountCheques(String accountNumber, Pageable pageable) {
        return PageResponse.of(cheques.findByNumcptechq(Keys.require(accountNumber, "accountNumber"), pageable), ChequeMapper::toChequeDto);
    }
}
