package org.altbankapi.k48.account.mapper;

import org.altbankapi.k48.account.dto.response.AccountDto;
import org.altbankapi.k48.account.dto.response.AccountSummaryDto;
import org.altbankapi.k48.account.dto.response.BalanceDto;
import org.altbankapi.k48.account.dto.response.FundReservationDto;
import org.altbankapi.k48.account.dto.response.MovementDto;
import org.altbankapi.k48.account.dto.response.SignatureDto;
import org.altbankapi.k48.account.dto.response.StatementDto;
import org.altbankapi.k48.account.entity.Account;
import org.altbankapi.k48.account.entity.FundReservation;
import org.altbankapi.k48.account.entity.LedgerEntry;
import org.altbankapi.k48.account.entity.Mandatary;

/**
 * Entity / view row to DTO mapping for the account module.
 *
 * <p>Static, null-safe and free of any logic: every field is a straight copy of the column the
 * DTO field documents (see the {@code TABLE.COLUMN} comment on each DTO field). Fields that are
 * computed or assembled from other tables are NOT set here; the service fills them in.
 */
public final class AccountMapper {

    private AccountMapper() {
    }

    /** Account to AccountDto. */
    public static AccountDto toAccountDto(Account e) {
        if (e == null) {
            return null;
        }
        return AccountDto.builder()
                .branchCode(e.getCodage())
                .accountNumber(e.getNumcpte())
                .currencyCode(e.getCoddev())
                .ribKey(e.getClecpte())
                .label(e.getLibcpte())
                .status(e.getEtatcpte())
                .customerCode(e.getCodmut())
                .productCode(e.getCodprod())
                .chapterCode(e.getCodchap())
                .accountNatureCode(e.getCodnatcpte())
                .managerCode(e.getCodgest())
                .accountingBalance(e.getSoldeComptable())
                .dailyBalance(e.getSoldeJournalier())
                .reservedAmount(e.getMontantReserve())
                .totalCredits(e.getCumulCredit())
                .totalDebits(e.getCumulDebit())
                .overdraftGranted(e.getDecouvertAccorde())
                .overdraftLimit(e.getMontDecouvert())
                .overdraftStartDate(e.getDteDebutDecouvert())
                .overdraftEndDate(e.getDteEchDecouvert())
                .openingDate(e.getDteOuverture())
                .closingDate(e.getDteFermture())
                .closingReason(e.getMotifFermeture())
                .lastMovementDate(e.getDteDernierMvt())
                .lastCreditDate(e.getDteDernierCred())
                .lastDebitDate(e.getDteDernierDeb())
                .oppositionDirection(e.getSensOppo())
                .build();
    }

    /** Account to AccountSummaryDto. */
    public static AccountSummaryDto toAccountSummaryDto(Account e) {
        if (e == null) {
            return null;
        }
        return AccountSummaryDto.builder()
                .branchCode(e.getCodage())
                .accountNumber(e.getNumcpte())
                .currencyCode(e.getCoddev())
                .label(e.getLibcpte())
                .status(e.getEtatcpte())
                .customerCode(e.getCodmut())
                .productCode(e.getCodprod())
                .openingDate(e.getDteOuverture())
                .build();
    }

    /** Account to BalanceDto. Not filled here (derived, set by the service): minimumBalance, availableBalance, historicalBalance, asOfDate. */
    public static BalanceDto toBalanceDto(Account e) {
        if (e == null) {
            return null;
        }
        return BalanceDto.builder()
                .branchCode(e.getCodage())
                .accountNumber(e.getNumcpte())
                .currencyCode(e.getCoddev())
                .accountingBalance(e.getSoldeComptable())
                .dailyBalance(e.getSoldeJournalier())
                .overdraftLimit(e.getMontDecouvert())
                .reservedAmount(e.getMontantReserve())
                .build();
    }

    /** FundReservation to FundReservationDto. */
    public static FundReservationDto toFundReservationDto(FundReservation e) {
        if (e == null) {
            return null;
        }
        return FundReservationDto.builder()
                .reference(e.getRefReservation())
                .branchCode(e.getCodage())
                .accountNumber(e.getNumcpte())
                .currencyCode(e.getCoddev())
                .customerCode(e.getCodclient())
                .amount(e.getMontantReserve())
                .commission(e.getCommission())
                .tax(e.getTaxe())
                .status(e.getEtatReservation())
                .reason(e.getMotif())
                .operationTypeCode(e.getCodtypeope())
                .reservationDate(e.getDateReservation())
                .releaseDate(e.getDateLevee())
                .transactionId(e.getTransId())
                .ebankingReference(e.getRefEbk())
                .build();
    }

    /** LedgerEntry to MovementDto. Not filled here (derived, set by the service): runningBalance. */
    public static MovementDto toMovementDto(LedgerEntry e) {
        if (e == null) {
            return null;
        }
        return MovementDto.builder()
                .entryDate(e.getDteecriture())
                .valueDate(e.getDtevaleur())
                .operationCode(e.getCodope())
                .branchCode(e.getCodage())
                .lineNumber(e.getNumordre())
                .description(e.getLibelle())
                .pieceReference(e.getRefpiece())
                .operationTypeCode(e.getCodtypeope())
                .journalCode(e.getCodjn())
                .debit(e.getMontantDebit())
                .credit(e.getMontantCredit())
                .status(e.getEtatecriture())
                .counterpartyAccount(e.getNumcptectp())
                .originatorName(e.getNomcltOrd())
                .beneficiaryName(e.getNomcltBenf())
                .reason(e.getMotif())
                .build();
    }

    /** Mandatary to SignatureDto. */
    public static SignatureDto toSignatureDto(Mandatary e) {
        if (e == null) {
            return null;
        }
        return SignatureDto.builder()
                .branchCode(e.getCodage())
                .mandataryId(e.getCodmand())
                .fullName(e.getNomprenommand())
                .customerCode(e.getCodclient())
                .accountNumber(e.getNumcpte())
                .currencyCode(e.getCoddev())
                .idDocumentType(e.getCodpid())
                .idDocumentNumber(e.getNumpiecemand())
                .idExpiryDate(e.getDtevalpiecemand())
                .address(e.getAdressemand())
                .phone1(e.getPhone1mand())
                .phone2(e.getPhone2mand())
                .build();
    }

    /** Account to StatementDto. Not filled here (derived, set by the service): from, to, openingBalance, closingBalance, totalDebits, totalCredits, movements. */
    public static StatementDto toStatementDto(Account e) {
        if (e == null) {
            return null;
        }
        return StatementDto.builder()
                .branchCode(e.getCodage())
                .accountNumber(e.getNumcpte())
                .currencyCode(e.getCoddev())
                .label(e.getLibcpte())
                .build();
    }
}
