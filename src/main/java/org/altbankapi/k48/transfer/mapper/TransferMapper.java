package org.altbankapi.k48.transfer.mapper;

import org.altbankapi.k48.transfer.dto.response.CompensableTransferDto;
import org.altbankapi.k48.transfer.dto.response.MultiLegTransferDto;
import org.altbankapi.k48.transfer.dto.response.MultiLegTransferLegDto;
import org.altbankapi.k48.transfer.dto.response.StandingOrderDto;
import org.altbankapi.k48.transfer.dto.response.TransferDto;
import org.altbankapi.k48.transfer.dto.response.TransferResultDto;
import org.altbankapi.k48.transfer.dto.response.TransferSummaryDto;
import org.altbankapi.k48.transfer.entity.MultiLegTransfer;
import org.altbankapi.k48.transfer.entity.MultiLegTransferDetail;
import org.altbankapi.k48.transfer.entity.StandingOrder;
import org.altbankapi.k48.transfer.entity.Transfer;
import org.altbankapi.k48.transfer.entity.view.CompensableTransferView;

/**
 * Entity / view row to DTO mapping for the transfer module.
 *
 * <p>Static, null-safe and free of any logic: every field is a straight copy of the column the
 * DTO field documents (see the {@code TABLE.COLUMN} comment on each DTO field). Fields that are
 * computed or assembled from other tables are NOT set here; the service fills them in.
 */
public final class TransferMapper {

    private TransferMapper() {
    }

    /** CompensableTransferView to CompensableTransferDto. */
    public static CompensableTransferDto toCompensableTransferDto(CompensableTransferView e) {
        if (e == null) {
            return null;
        }
        return CompensableTransferDto.builder()
                .reference(e.getRefvir())
                .branchCode(e.getCodage())
                .currencyCode(e.getCoddev())
                .amount(e.getMontvir())
                .accountingDate(e.getDtecomptable())
                .clearingDate(e.getDtecompens())
                .operationTypeCode(e.getCodtypeope())
                .operationCode(e.getCodope())
                .status(e.getEtatope())
                .debitAccount(e.getNumcpteDb())
                .creditAccount(e.getNumcpteCr())
                .originator(e.getDonneurOrdre())
                .beneficiaryName(e.getNomBeneficiaire())
                .beneficiaryAccount(e.getNumcpteBenef())
                .bankCode(e.getCodbnk())
                .counterCode(e.getCodguichet())
                .reason(e.getMotif())
                .clearingType(e.getTypecompens())
                .build();
    }

    /** MultiLegTransfer to MultiLegTransferDto. Not filled here (derived, set by the service): legs. */
    public static MultiLegTransferDto toMultiLegTransferDto(MultiLegTransfer e) {
        if (e == null) {
            return null;
        }
        return MultiLegTransferDto.builder()
                .transactionId(e.getTransId())
                .multipleTransferId(e.getVirMultId())
                .build();
    }

    /** MultiLegTransferDetail to MultiLegTransferLegDto. */
    public static MultiLegTransferLegDto toMultiLegTransferLegDto(MultiLegTransferDetail e) {
        if (e == null) {
            return null;
        }
        return MultiLegTransferLegDto.builder()
                .id(e.getId())
                .bankCode(e.getBanqueCode())
                .counterCode(e.getGuichetCode())
                .currencyIso(e.getDevCpteIso())
                .interBank(e.getInterBank())
                .accountLabel(e.getLibCompte())
                .amount(e.getMntDev())
                .operationCurrencyAmount(e.getMntDevOpe())
                .beneficiaryName(e.getBenefNom())
                .rib(e.getRibCompte())
                .build();
    }

    /** StandingOrder/Transfer to StandingOrderDto. Secondary source(s) may be null. */
    public static StandingOrderDto toStandingOrderDto(StandingOrder e, Transfer s1) {
        if (e == null) {
            return null;
        }
        return StandingOrderDto.builder()
                .reference(e.getRefvir())
                .branchCode(e.getCodage())
                .periodicity(e.getPeriodiciteVirement())
                .status(e.getEtatVirement())
                .numberOfInstallments(e.getNombreEcheance())
                .firstDueDate(e.getDtepreechvir())
                .nextDueDate(e.getDteech())
                .lastExecutionDate(e.getDteDerExec())
                .suspensionStart(e.getDtedebsuspvirperm())
                .suspensionEnd(e.getDtefinsuspvirperm())
                .stopDate(e.getDateArret())
                .amount(s1 == null ? null : s1.getMontvir())
                .currencyCode(s1 == null ? null : s1.getCoddev())
                .beneficiary(s1 == null ? null : s1.getBeneficiaire())
                .build();
    }

    /** Transfer to TransferDto. */
    public static TransferDto toTransferDto(Transfer e) {
        if (e == null) {
            return null;
        }
        return TransferDto.builder()
                .reference(e.getRefvir())
                .branchCode(e.getCodage())
                .currencyCode(e.getCoddev())
                .amount(e.getMontvir())
                .transferType(e.getTypevir())
                .nature(e.getNatvir())
                .operationTypeCode(e.getCodtypeope())
                .operationCode(e.getCodope())
                .status(e.getEtatvir())
                .reason(e.getMotif())
                .accountingDate(e.getDtecomp())
                .debitAccount(e.getCpteadebiter())
                .debitCurrencyCode(e.getCoddevCptedb())
                .debitAmount(e.getMontantvirDebit())
                .debitValueDate(e.getDtevaldb())
                .creditAccount(e.getCpteacrediter())
                .creditCurrencyCode(e.getCoddevCptcr())
                .creditAmount(e.getMontvircredit())
                .creditValueDate(e.getDtevalcr())
                .originator(e.getDonneurOrdre())
                .originatorCustomerCode(e.getCodclientod())
                .originatorAddress(e.getAdresseOrd())
                .beneficiary(e.getBeneficiaire())
                .beneficiaryCustomerCode(e.getCodclientben())
                .beneficiaryAccount(e.getCompteBenef())
                .beneficiaryAddress(e.getAdrbenefvir())
                .destinationBranchCode(e.getCodagedest())
                .bankCode(e.getCodbnk())
                .counterCode(e.getCodguichet())
                .commission(e.getCommission())
                .tax(e.getTaxe())
                .exchangeRate(e.getTauxChange())
                .clearingType(e.getTypecompens())
                .build();
    }

    /** Transfer to TransferResultDto. Not filled here (derived, set by the service): balancePosted, message. */
    public static TransferResultDto toTransferResultDto(Transfer e) {
        if (e == null) {
            return null;
        }
        return TransferResultDto.builder()
                .reference(e.getRefvir())
                .branchCode(e.getCodage())
                .operationTypeCode(e.getCodtypeope())
                .status(e.getEtatvir())
                .build();
    }

    /** Transfer to TransferSummaryDto. */
    public static TransferSummaryDto toTransferSummaryDto(Transfer e) {
        if (e == null) {
            return null;
        }
        return TransferSummaryDto.builder()
                .reference(e.getRefvir())
                .branchCode(e.getCodage())
                .currencyCode(e.getCoddev())
                .amount(e.getMontvir())
                .transferType(e.getTypevir())
                .operationTypeCode(e.getCodtypeope())
                .status(e.getEtatvir())
                .accountingDate(e.getDtecomp())
                .originator(e.getDonneurOrdre())
                .beneficiary(e.getBeneficiaire())
                .build();
    }
}
