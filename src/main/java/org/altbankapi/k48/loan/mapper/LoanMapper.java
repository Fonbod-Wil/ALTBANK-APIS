package org.altbankapi.k48.loan.mapper;

import org.altbankapi.k48.loan.dto.response.InstallmentDto;
import org.altbankapi.k48.loan.dto.response.LoanDto;
import org.altbankapi.k48.loan.dto.response.LoanSummaryDto;
import org.altbankapi.k48.loan.dto.response.OverdraftDto;
import org.altbankapi.k48.loan.entity.Loan;
import org.altbankapi.k48.loan.entity.LoanInstallment;
import org.altbankapi.k48.loan.entity.Overdraft;

/**
 * Entity / view row to DTO mapping for the loan module.
 *
 * <p>Static, null-safe and free of any logic: every field is a straight copy of the column the
 * DTO field documents (see the {@code TABLE.COLUMN} comment on each DTO field). Fields that are
 * computed or assembled from other tables are NOT set here; the service fills them in.
 */
public final class LoanMapper {

    private LoanMapper() {
    }

    /** LoanInstallment to InstallmentDto. */
    public static InstallmentDto toInstallmentDto(LoanInstallment e) {
        if (e == null) {
            return null;
        }
        return InstallmentDto.builder()
                .installmentId(e.getCodech())
                .branchCode(e.getCodage())
                .amendmentReference(e.getRefave())
                .number(e.getNumordre())
                .dueDate(e.getDteech())
                .status(e.getEtatech())
                .installmentAmount(e.getMontech())
                .principal(e.getAmortech())
                .interest(e.getMontintech())
                .tax(e.getMonttaxeech())
                .interestInclTax(e.getMontintttcech())
                .remainingPrincipal(e.getMontcaprestech())
                .principalPaid(e.getAmortpaye())
                .interestPaid(e.getIntpaye())
                .taxPaid(e.getTaxepaye())
                .lateInterest(e.getMontintretech())
                .paymentDate(e.getDtepaieech())
                .unpaidSince(e.getDteimpech())
                .build();
    }

    /** Loan to LoanDto. Not filled here (derived, set by the service): residualAmount. */
    public static LoanDto toLoanDto(Loan e) {
        if (e == null) {
            return null;
        }
        return LoanDto.builder()
                .loanReference(e.getRefcred())
                .branchCode(e.getCodage())
                .currencyCode(e.getCoddev())
                .customerCode(e.getCodmut())
                .status(e.getEtatcredit())
                .loanTypeCode(e.getCodtypecred())
                .purpose(e.getMotif())
                .requestedAmount(e.getMontsollicite())
                .approvedAmount(e.getMontacc())
                .disbursedAmount(e.getMontantMisePlace())
                .requestedInstallments(e.getNbrEcheanceSol())
                .approvedInstallments(e.getNbreEcheanceAcc())
                .periodicity(e.getPeriodiciteEch())
                .interestRate(e.getTauxInteret())
                .commission(e.getCommission())
                .insuranceAmount(e.getMontassurance())
                .approvalDate(e.getDteacc())
                .committeeDate(e.getDteComite())
                .firstInstallmentDate(e.getDtefirstech())
                .lastInstallmentDate(e.getDtederech())
                .lastDisbursementDate(e.getDtederdeblo())
                .principalAccount(e.getCptePrincipal())
                .unpaidAccount(e.getCpteImpaye())
                .build();
    }

    /** Loan to LoanSummaryDto. */
    public static LoanSummaryDto toLoanSummaryDto(Loan e) {
        if (e == null) {
            return null;
        }
        return LoanSummaryDto.builder()
                .loanReference(e.getRefcred())
                .branchCode(e.getCodage())
                .currencyCode(e.getCoddev())
                .customerCode(e.getCodmut())
                .status(e.getEtatcredit())
                .loanTypeCode(e.getCodtypecred())
                .approvedAmount(e.getMontacc())
                .approvalDate(e.getDteacc())
                .build();
    }

    /** Overdraft to OverdraftDto. */
    public static OverdraftDto toOverdraftDto(Overdraft e) {
        if (e == null) {
            return null;
        }
        return OverdraftDto.builder()
                .reference(e.getRefdec())
                .branchCode(e.getCodage())
                .accountNumber(e.getNumcpte())
                .currencyCode(e.getCoddev())
                .status(e.getEtatdec())
                .amount(e.getMontant())
                .usedAmount(e.getMontDecuti())
                .rate(e.getTauxDvert())
                .teg(e.getTeg())
                .commission(e.getComdec())
                .tax(e.getTaxedec())
                .reason(e.getMotifdec())
                .creationDate(e.getDtedec())
                .startDate(e.getDtedebdec())
                .endDate(e.getDtefindec())
                .releaseDate(e.getDtelev())
                .loanTypeCode(e.getCodtypecred())
                .build();
    }
}
