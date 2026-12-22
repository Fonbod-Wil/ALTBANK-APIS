package org.altbankapi.k48.cheque.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.cheque.dto.request.ChequeBookFilter;
import org.altbankapi.k48.cheque.dto.response.ChequeBookDto;
import org.altbankapi.k48.cheque.dto.response.ChequeTypeDto;
import org.altbankapi.k48.cheque.mapper.ChequeMapper;
import org.altbankapi.k48.cheque.repository.ChequeBookRepository;
import org.altbankapi.k48.cheque.repository.ChequeBookTypeRepository;
import org.altbankapi.k48.cheque.repository.spec.ChequeBookSpecifications;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Cheque books (CHEQUIER) and cheque book types (TYPE_CHEQUIER). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ChequeBookService {

    private final ChequeBookRepository chequeBooks;
    private final ChequeBookTypeRepository chequeBookTypes;

    /** One cheque book by its reference. */
    public ChequeBookDto getChequeBook(String reference) {
        String ref = Keys.require(reference, "reference");
        return chequeBooks.findById(ref).map(ChequeMapper::toChequeBookDto)
                .orElseThrow(() -> new ResourceNotFoundException("Cheque book", ref));
    }

    /** Filtered, paged cheque book list (branch, account, status; all optional). */
    public PageResponse<ChequeBookDto> searchChequeBooks(ChequeBookFilter filter, Pageable pageable) {
        return PageResponse.of(chequeBooks.findAll(ChequeBookSpecifications.from(filter), pageable), ChequeMapper::toChequeBookDto);
    }

    /** Cheque books of one account in one currency, most recently delivered first. */
    public List<ChequeBookDto> getAccountChequeBooks(String accountNumber, String currencyCode) {
        return chequeBooks.findByNumcpteperAndCoddevOrderByDteremisechrDesc(
                        Keys.require(accountNumber, "accountNumber"), Keys.require(currencyCode, "currencyCode"))
                .stream().map(ChequeMapper::toChequeBookDto).toList();
    }

    /** Cheque book types offered by a branch in a currency. */
    public List<ChequeTypeDto> getChequeBookTypes(String branchCode, String currencyCode) {
        return chequeBookTypes.findByCodageAndCoddevOrderByReftchrAsc(
                        Keys.require(branchCode, "branchCode"), Keys.require(currencyCode, "currencyCode"))
                .stream().map(ChequeMapper::toChequeTypeDto).toList();
    }

    /** One cheque book type by its reference. */
    public ChequeTypeDto getChequeBookType(String reference) {
        String ref = Keys.require(reference, "reference");
        return chequeBookTypes.findById(ref).map(ChequeMapper::toChequeTypeDto)
                .orElseThrow(() -> new ResourceNotFoundException("Cheque book type", ref));
    }
}
