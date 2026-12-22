package org.altbankapi.k48.moneyservice.mapper;

import org.altbankapi.k48.moneyservice.dto.response.FlashCashDouaneDto;
import org.altbankapi.k48.moneyservice.dto.response.FlashCashStockDto;
import org.altbankapi.k48.moneyservice.dto.response.FlashCashTxDto;
import org.altbankapi.k48.moneyservice.dto.response.FlashTransferDto;
import org.altbankapi.k48.moneyservice.dto.response.MoneyGramTxDto;
import org.altbankapi.k48.moneyservice.entity.FlashCash;
import org.altbankapi.k48.moneyservice.entity.FlashCashCustoms;
import org.altbankapi.k48.moneyservice.entity.FlashTransfer;
import org.altbankapi.k48.moneyservice.entity.MoneyGramOperation;
import org.altbankapi.k48.moneyservice.entity.view.FlashCashStockView;

/**
 * Entity / view row to DTO mapping for the moneyservice module.
 *
 * <p>Static, null-safe and free of any logic: every field is a straight copy of the column the
 * DTO field documents (see the {@code TABLE.COLUMN} comment on each DTO field). Fields that are
 * computed or assembled from other tables are NOT set here; the service fills them in.
 */
public final class MoneyserviceMapper {

    private MoneyserviceMapper() {
    }

    /** FlashCashCustoms to FlashCashDouaneDto. */
    public static FlashCashDouaneDto toFlashCashDouaneDto(FlashCashCustoms e) {
        if (e == null) {
            return null;
        }
        return FlashCashDouaneDto.builder()
                .number(e.getNumfcd())
                .branchCode(e.getCodage())
                .status(e.getEtatFcd())
                .previousStatus(e.getEtatpreFcd())
                .value(e.getValeurFcd())
                .currencyCode(e.getCoddev())
                .statusDate(e.getDtesitFcd())
                .operationReference(e.getRefopeFcd())
                .build();
    }

    /** FlashCashStockView to FlashCashStockDto. */
    public static FlashCashStockDto toFlashCashStockDto(FlashCashStockView e) {
        if (e == null) {
            return null;
        }
        return FlashCashStockDto.builder()
                .number(e.getNumfc())
                .typeReference(e.getReftypefc())
                .coupon(e.getCoupfc())
                .couponValue(e.getValcoupfc())
                .currencyCode(e.getCoddev())
                .branchCode(e.getCodage())
                .bankCode(e.getCodbank())
                .issuer(e.getEmetteur())
                .initialStatus(e.getEtatinitfc())
                .currentStatus(e.getEtatactfc())
                .saleDate(e.getDtevente())
                .redemptionDate(e.getDteremb())
                .build();
    }

    /** FlashCash to FlashCashTxDto. */
    public static FlashCashTxDto toFlashCashTxDto(FlashCash e) {
        if (e == null) {
            return null;
        }
        return FlashCashTxDto.builder()
                .number(e.getNumfc())
                .typeReference(e.getReftypefc())
                .coupon(e.getCoupfc())
                .couponValue(e.getValcoupfc())
                .currencyCode(e.getCoddev())
                .branchCode(e.getCodage())
                .payingBranchCode(e.getCodagePaie())
                .status(e.getEtatactfc())
                .supplyDate(e.getDteappro())
                .saleDate(e.getDtevente())
                .redemptionDate(e.getDteremb())
                .oppositionDate(e.getDteoppo())
                .build();
    }

    /** FlashTransfer to FlashTransferDto. */
    public static FlashTransferDto toFlashTransferDto(FlashTransfer e) {
        if (e == null) {
            return null;
        }
        return FlashTransferDto.builder()
                .transactionId(e.getTransId())
                .referenceNumber(e.getReferenceNumber())
                .beneficiaryName(e.getBenefName())
                .beneficiaryPhone(e.getBenefPhone())
                .senderPhone(e.getSenderPhone())
                .senderCountry(e.getSenderCountry())
                .senderCurrency(e.getSenderCurr())
                .receiverCountry(e.getReceiverCountry())
                .receiverCurrency(e.getReceiverCurrency())
                .fees(e.getMontFrais())
                .build();
    }

    /** MoneyGramOperation to MoneyGramTxDto. */
    public static MoneyGramTxDto toMoneyGramTxDto(MoneyGramOperation e) {
        if (e == null) {
            return null;
        }
        return MoneyGramTxDto.builder()
                .reference(e.getRefopemng())
                .branchCode(e.getCodage())
                .operationType(e.getTypeOpe())
                .operationTypeCode(e.getCodtypeope())
                .operationCode(e.getCodope())
                .status(e.getEtatope())
                .customerName(e.getMngnom())
                .accountNumber(e.getNumcpte())
                .cashDeskCode(e.getCodcais())
                .currencyCode(e.getCoddev())
                .amount(e.getMontant())
                .amountLocal(e.getMontdevnat())
                .commission(e.getTotalCom())
                .tax(e.getTotalTaxe())
                .amountToRemit(e.getMontARemettre())
                .amountRemitted(e.getMontEffRemis())
                .countryCode(e.getCodpays())
                .accountingDate(e.getDteComptable())
                .reason(e.getMotif())
                .build();
    }
}
