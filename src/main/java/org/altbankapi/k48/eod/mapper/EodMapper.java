package org.altbankapi.k48.eod.mapper;

import org.altbankapi.k48.eod.dto.response.AccountClosureDto;
import org.altbankapi.k48.eod.dto.response.EodProgramDto;
import org.altbankapi.k48.eod.dto.response.InterestJournalDto;
import org.altbankapi.k48.eod.entity.AccountClosingCondition;
import org.altbankapi.k48.eod.entity.ClosingCondition;
import org.altbankapi.k48.eod.entity.EodProgram;
import org.altbankapi.k48.eod.entity.InterestJournal;
import org.altbankapi.k48.eod.entity.InterestJournalHistory;

/**
 * Entity / view row to DTO mapping for the eod module.
 *
 * <p>Static, null-safe and free of any logic: every field is a straight copy of the column the
 * DTO field documents (see the {@code TABLE.COLUMN} comment on each DTO field). Fields that are
 * computed or assembled from other tables are NOT set here; the service fills them in.
 */
public final class EodMapper {

    private EodMapper() {
    }

    /** ClosingCondition/AccountClosingCondition to AccountClosureDto. Secondary source(s) may be null. */
    public static AccountClosureDto toAccountClosureDto(ClosingCondition e, AccountClosingCondition s1) {
        if (e == null) {
            return null;
        }
        return AccountClosureDto.builder()
                .branchCode(s1 == null ? null : s1.getCodage())
                .accountNumber(s1 == null ? null : s1.getNumcpte())
                .currencyCode(s1 == null ? null : s1.getCoddev())
                .conditionReference(s1 == null ? null : s1.getRefcondarrete())
                .conditionLabel(e.getLibcondArrete())
                .periodicity(e.getPeriodarrete())
                .debitInterestRate(e.getTauxIntDeb())
                .creditInterestRate(e.getTauxIntCred())
                .fixedFees(e.getFraisFixes())
                .build();
    }

    /** EodProgram to EodProgramDto. */
    public static EodProgramDto toEodProgramDto(EodProgram e) {
        if (e == null) {
            return null;
        }
        return EodProgramDto.builder()
                .reference(e.getRefprog())
                .branchCode(e.getCodage())
                .label(e.getLibprog())
                .creationDate(e.getDtecrea())
                .started(e.getStarted())
                .executed(e.getExecuted())
                .blocking(e.getBloquant())
                .disabled(e.getDisabled())
                .build();
    }

    /** InterestJournal to InterestJournalDto. */
    public static InterestJournalDto toInterestJournalDto(InterestJournal e) {
        if (e == null) {
            return null;
        }
        return InterestJournalDto.builder()
                .accountNumber(e.getNumcpte())
                .branchCode(e.getCodage())
                .currencyCode(e.getCoddev())
                .operationCode(e.getCodope())
                .accountingDate(e.getDtecomptable())
                .valueDate(e.getDteValeur())
                .debitInterest(e.getInteretDebiteur())
                .creditInterest(e.getInteretCrediteur())
                .fixedFees(e.getFraisFixe())
                .overdraftCommission(e.getComDecouvert())
                .movementCommission(e.getComMouvement())
                .vat(e.getTva())
                .status(e.getEtatecriture())
                .build();
    }

    /** InterestJournalHistory (archived period) to InterestJournalDto: same columns as the live journal. */
    public static InterestJournalDto toInterestJournalDto(InterestJournalHistory e) {
        if (e == null) {
            return null;
        }
        return InterestJournalDto.builder()
                .accountNumber(e.getNumcpte())
                .branchCode(e.getCodage())
                .currencyCode(e.getCoddev())
                .operationCode(e.getCodope())
                .accountingDate(e.getDtecomptable())
                .valueDate(e.getDteValeur())
                .debitInterest(e.getInteretDebiteur())
                .creditInterest(e.getInteretCrediteur())
                .fixedFees(e.getFraisFixe())
                .overdraftCommission(e.getComDecouvert())
                .movementCommission(e.getComMouvement())
                .vat(e.getTva())
                .status(e.getEtatecriture())
                .build();
    }

    /** Link row alone to AccountClosureDto, for a link whose condition is missing from COND_ARRETE: condition fields stay null. */
    public static AccountClosureDto toAccountClosureDto(AccountClosingCondition link) {
        if (link == null) {
            return null;
        }
        return AccountClosureDto.builder()
                .branchCode(link.getCodage())
                .accountNumber(link.getNumcpte())
                .currencyCode(link.getCoddev())
                .conditionReference(link.getRefcondarrete())
                .build();
    }
}
