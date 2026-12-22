package org.altbankapi.k48.loan.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.loan.dto.request.LoanFilter;
import org.altbankapi.k48.loan.dto.response.LoanDto;
import org.altbankapi.k48.loan.dto.response.LoanSummaryDto;
import org.altbankapi.k48.loan.entity.Loan;
import org.altbankapi.k48.loan.entity.id.LoanId;
import org.altbankapi.k48.loan.mapper.LoanMapper;
import org.altbankapi.k48.loan.repository.LoanRepository;
import org.altbankapi.k48.loan.repository.spec.LoanSpecifications;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Read use cases on loans (CREDIT). A loan is identified by (loan reference, branch). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LoanService {

    private final LoanRepository loans;

    /** One loan by its full key. residualAmount is not filled: its source query is not confirmed. */
    public LoanDto getLoan(String loanReference, String branchCode) {
        return LoanMapper.toLoanDto(requireLoan(loanReference, branchCode));
    }

    /** Filtered, paged loan list (branch, currency, customer, status, loan type; all optional). */
    public PageResponse<LoanSummaryDto> searchLoans(LoanFilter filter, Pageable pageable) {
        return PageResponse.of(loans.findAll(LoanSpecifications.from(filter), pageable), LoanMapper::toLoanSummaryDto);
    }

    /** All loans of one customer, most recently approved first. */
    public List<LoanSummaryDto> getCustomerLoans(String customerCode) {
        String code = Keys.require(customerCode, "customerCode");
        return loans.findByCodmutOrderByDteaccDesc(code).stream().map(LoanMapper::toLoanSummaryDto).toList();
    }

    /** Loads the loan entity or fails with 404 (for other services; never expose from a controller). */
    public Loan requireLoan(String loanReference, String branchCode) {
        LoanId id = new LoanId(Keys.require(loanReference, "loanReference"), Keys.require(branchCode, "branchCode"));
        return loans.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Loan", id.getRefcred() + "/" + id.getCodage()));
    }
}
