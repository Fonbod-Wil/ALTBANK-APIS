package org.altbankapi.k48.termdeposit.mapper;

import org.altbankapi.k48.termdeposit.dto.response.CashCertificateDto;
import org.altbankapi.k48.termdeposit.dto.response.TermDepositDto;
import org.altbankapi.k48.termdeposit.entity.CashCertificate;
import org.altbankapi.k48.termdeposit.entity.TermDeposit;
import org.altbankapi.k48.termdeposit.entity.view.TermDepositView;

/**
 * Entity / view row to DTO mapping for the termdeposit module.
 *
 * <p>Static, null-safe and free of any logic: every field is a straight copy of the column the
 * DTO field documents (see the {@code TABLE.COLUMN} comment on each DTO field). Fields that are
 * computed or assembled from other tables are NOT set here; the service fills them in.
 */
public final class TermdepositMapper {

    private TermdepositMapper() {
    }

    /** CashCertificate to CashCertificateDto. */
    public static CashCertificateDto toCashCertificateDto(CashCertificate e) {
        if (e == null) {
            return null;
        }
        return CashCertificateDto.builder()
                .certificateNumber(e.getNumbc())
                .branchCode(e.getCodage())
                .currencyCode(e.getCoddev())
                .customerCode(e.getCodclient())
                .typeCode(e.getCodtbc())
                .bearerName(e.getNomPorteurBc())
                .registered(e.getBcnominatif())
                .pledged(e.getBcnanti())
                .amount(e.getMontantbc())
                .interestRate(e.getTauxInteretbc())
                .status(e.getEtatbc())
                .situation(e.getSituationbc())
                .effectiveDate(e.getDteeffetbc())
                .maturityDate(e.getDteechbc())
                .interestPaidToDate(e.getCumulintverbc())
                .taxToDate(e.getCumultaxeperbc())
                .build();
    }

    /** TermDeposit to TermDepositDto. */
    public static TermDepositDto toTermDepositDto(TermDeposit e) {
        if (e == null) {
            return null;
        }
        return TermDepositDto.builder()
                .depositNumber(e.getNumdat())
                .branchCode(e.getCodage())
                .currencyCode(e.getCoddev())
                .customerCode(e.getCodclient())
                .typeCode(e.getCodtdat())
                .amount(e.getMontant())
                .interestRate(e.getTauxInteret())
                .status(e.getEtatdat())
                .situation(e.getSituationdat())
                .executionDate(e.getDteexecdat())
                .effectiveDate(e.getDteeffetdat())
                .maturityDate(e.getDteechdat())
                .interestPeriodicity(e.getPeriodeverintdat())
                .interestPaidToDate(e.getCumulintverdat())
                .taxToDate(e.getCumultaxeperdat())
                .debitAccount(e.getCpteDebiter())
                .depositAccount(e.getCpteDat())
                .interestAccount(e.getCpteInteret())
                .pledged(e.getNantidat())
                .build();
    }

    /**
     * TermDepositView (VUE of DAT) to TermDepositDto. The view carries no customer, type, status, execution
     * date or commission columns: customerCode, typeCode, status and executionDate stay null (and taxToDate,
     * which has no view column).
     */
    public static TermDepositDto toTermDepositDto(TermDepositView e) {
        if (e == null) {
            return null;
        }
        return TermDepositDto.builder()
                .depositNumber(e.getNumdat())
                .branchCode(e.getCodage())
                .currencyCode(e.getCoddev())
                .amount(e.getMontant())
                .interestRate(e.getTauxInteret())
                .situation(e.getSituationdat())
                .effectiveDate(e.getDteeffetdat())
                .maturityDate(e.getDteechdat())
                .interestPeriodicity(e.getPeriodeverintdat())
                .interestPaidToDate(e.getCumulintverdat())
                .debitAccount(e.getCpteDebiter())
                .depositAccount(e.getCpteDat())
                .interestAccount(e.getCpteInteret())
                .pledged(e.getNantidat())
                .build();
    }
}
