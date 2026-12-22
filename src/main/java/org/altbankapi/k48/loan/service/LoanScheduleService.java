package org.altbankapi.k48.loan.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.loan.dto.response.InstallmentDto;
import org.altbankapi.k48.loan.entity.Loan;
import org.altbankapi.k48.loan.entity.LoanAmendment;
import org.altbankapi.k48.loan.mapper.LoanMapper;
import org.altbankapi.k48.loan.repository.LoanAmendmentRepository;
import org.altbankapi.k48.loan.repository.LoanInstallmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/** Repayment schedule of a loan: installments (ECHEANCE) hang on an amendment (AVENANT) of the loan. */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LoanScheduleService {

    private final LoanService loanService;
    private final LoanAmendmentRepository amendments;
    private final LoanInstallmentRepository installments;

    /** Installments of the latest amendment of the loan, in due-date order. */
    public List<InstallmentDto> getSchedule(String loanReference, String branchCode) {
        Loan loan = loanService.requireLoan(loanReference, branchCode);
        LoanAmendment latest = amendments
                .findFirstByRefcredAndCodageOrderByDtecreationDesc(loan.getRefcred(), loan.getCodage())
                .orElseThrow(() -> new ResourceNotFoundException("Amendment of loan", loan.getRefcred() + "/" + loan.getCodage()));
        return readInstallments(latest.getRefave(), loan.getCodage());
    }

    /** Installments of one given amendment of the loan, in due-date order. */
    public List<InstallmentDto> getAmendmentSchedule(String loanReference, String branchCode, BigDecimal amendmentReference) {
        Loan loan = loanService.requireLoan(loanReference, branchCode);
        Keys.require(amendmentReference, "amendmentReference");
        boolean belongs = amendments.findByRefcredAndCodageOrderByDtecreationAsc(loan.getRefcred(), loan.getCodage())
                .stream().anyMatch(a -> amendmentReference.compareTo(a.getRefave()) == 0);
        if (!belongs) {
            throw new ResourceNotFoundException("Amendment", amendmentReference + " of loan " + loan.getRefcred() + "/" + loan.getCodage());
        }
        return readInstallments(amendmentReference, loan.getCodage());
    }

    private List<InstallmentDto> readInstallments(BigDecimal amendmentReference, String branchCode) {
        return installments.findByRefaveAndCodageOrderByDteechAsc(amendmentReference, branchCode)
                .stream().map(LoanMapper::toInstallmentDto).toList();
    }
}
