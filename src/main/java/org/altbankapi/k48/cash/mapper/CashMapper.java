package org.altbankapi.k48.cash.mapper;

import org.altbankapi.k48.cash.dto.response.CashJournalDto;
import org.altbankapi.k48.cash.dto.response.CashOperationDto;
import org.altbankapi.k48.cash.dto.response.CashierPositionDto;
import org.altbankapi.k48.cash.dto.response.CashierSessionDto;
import org.altbankapi.k48.cash.dto.response.InterCashTransferDto;
import org.altbankapi.k48.cash.entity.CashDesk;
import org.altbankapi.k48.cash.entity.CashDeskDay;
import org.altbankapi.k48.cash.entity.CashOperation;
import org.altbankapi.k48.cash.entity.InterCashTransfer;

/**
 * Entity / view row to DTO mapping for the cash module.
 *
 * <p>Static, null-safe and free of any logic: every field is a straight copy of the column the
 * DTO field documents (see the {@code TABLE.COLUMN} comment on each DTO field). Fields that are
 * computed or assembled from other tables are NOT set here; the service fills them in.
 */
public final class CashMapper {

    private CashMapper() {
    }

    /** CashDeskDay to CashJournalDto. Not filled here (derived, set by the service): from, to, sessions, operations. */
    public static CashJournalDto toCashJournalDto(CashDeskDay e) {
        if (e == null) {
            return null;
        }
        return CashJournalDto.builder()
                .cashDeskCode(e.getCodcais())
                .branchCode(e.getCodage())
                .build();
    }

    /** CashOperation to CashOperationDto. */
    public static CashOperationDto toCashOperationDto(CashOperation e) {
        if (e == null) {
            return null;
        }
        return CashOperationDto.builder()
                .operationCode(e.getCodope())
                .branchCode(e.getCodage())
                .day(e.getDtejour())
                .accountingDate(e.getDteComptable())
                .valueDate(e.getDtevaleur())
                .operationTypeCode(e.getCodtypeope())
                .cashDeskCode(e.getCodcais())
                .accountNumber(e.getNumcpte())
                .accountCurrencyCode(e.getCoddevcpte())
                .currencyIso(e.getCodisoDev())
                .grossAmount(e.getMontbrutDevope())
                .netAmount(e.getMontnetDevope())
                .actualAmount(e.getMontreelDevope())
                .grossAmountCash(e.getMontbrutDevcais())
                .netAmountCash(e.getMontnetDevcais())
                .actualAmountCash(e.getMontreelDevcais())
                .grossAmountLocal(e.getMontbrutDevnat())
                .netAmountLocal(e.getMontnetDevnat())
                .actualAmountLocal(e.getMontreelDevnat())
                .exchangeRate(e.getTauxChge())
                .commission(e.getComdevope())
                .tax(e.getTaxedevope())
                .clientName(e.getNomClient())
                .beneficiary(e.getBeneficiare())
                .description(e.getLibope())
                .reason(e.getMotif())
                .status(e.getEtatope())
                .pieceReference(e.getRefpiece())
                .userCode(e.getCoduti())
                .build();
    }

    /** CashDeskDay to CashierPositionDto. */
    public static CashierPositionDto toCashierPositionDto(CashDeskDay e) {
        if (e == null) {
            return null;
        }
        return CashierPositionDto.builder()
                .cashDeskCode(e.getCodcais())
                .branchCode(e.getCodage())
                .accountingDate(e.getDteComptable())
                .currencyCode(e.getCoddev())
                .openingBalance(e.getSoldeVeille())
                .supplyBalance(e.getSoldeApprov())
                .adjustmentBalance(e.getSoldeAjustage())
                .systemBalance(e.getSoldeInfor())
                .closingBalance(e.getSoldeArreter())
                .closed(e.getCaisseArrete())
                .build();
    }

    /** CashDeskDay/CashDesk to CashierSessionDto. Secondary source(s) may be null. */
    public static CashierSessionDto toCashierSessionDto(CashDeskDay e, CashDesk s1) {
        if (e == null) {
            return null;
        }
        return CashierSessionDto.builder()
                .cashDeskCode(e.getCodcais())
                .branchCode(e.getCodage())
                .accountingDate(e.getDteComptable())
                .cashierUser(e.getCodutiCais())
                .currencyCode(e.getCoddev())
                .openingBalance(e.getSoldeVeille())
                .closingBalance(e.getSoldeArreter())
                .adjustmentOk(e.getAjustageOk())
                .adjusted(e.getCaisseAjustee())
                .closed(e.getCaisseArrete())
                .adjustedBy(e.getCodutiAjuste())
                .closedBy(e.getCodutiArrete())
                .cashDeskName(s1 == null ? null : s1.getNomcais())
                .build();
    }

    /** InterCashTransfer to InterCashTransferDto. */
    public static InterCashTransferDto toInterCashTransferDto(InterCashTransfer e) {
        if (e == null) {
            return null;
        }
        return InterCashTransferDto.builder()
                .reference(e.getRefTrans())
                .branchCode(e.getCodage())
                .amount(e.getMontant())
                .currencyCode(e.getCoddev())
                .mode(e.getModtrans())
                .status(e.getEtattrans())
                .operationStatus(e.getEtatope())
                .sourceCashDesk(e.getCodcaisS())
                .targetCashDesk(e.getCodcaisC())
                .sourceAccount(e.getNumcpteS())
                .targetAccount(e.getNumcpteC())
                .sourceBranch(e.getCodageO())
                .destinationBranch(e.getCodageD())
                .issueDate(e.getDtecompi())
                .receiptDate(e.getDtecomps())
                .pieceReference(e.getRefpiece())
                .build();
    }
}
