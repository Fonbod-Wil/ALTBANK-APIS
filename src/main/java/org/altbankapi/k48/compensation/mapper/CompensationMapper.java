package org.altbankapi.k48.compensation.mapper;

import org.altbankapi.k48.compensation.dto.response.CBIPTransactionDto;
import org.altbankapi.k48.compensation.dto.response.CompensationItemDto;
import org.altbankapi.k48.compensation.dto.response.CompensationSessionDto;
import org.altbankapi.k48.compensation.dto.response.CompensationStatusDto;
import org.altbankapi.k48.compensation.entity.CbipImport;
import org.altbankapi.k48.compensation.entity.CompensationChequeDetail;
import org.altbankapi.k48.compensation.entity.CompensationSession;
import org.altbankapi.k48.compensation.entity.view.CbipImportDetail;
import org.altbankapi.k48.compensation.entity.view.CompensationSessionView;

/**
 * Entity / view row to DTO mapping for the compensation module.
 *
 * <p>Static, null-safe and free of any logic: every field is a straight copy of the column the
 * DTO field documents (see the {@code TABLE.COLUMN} comment on each DTO field). Fields that are
 * computed or assembled from other tables are NOT set here; the service fills them in.
 */
public final class CompensationMapper {

    private CompensationMapper() {
    }

    /** CbipImportDetail/CbipImport to CBIPTransactionDto. Secondary source(s) may be null. */
    public static CBIPTransactionDto toCBIPTransactionDto(CbipImportDetail e, CbipImport s1) {
        if (e == null) {
            return null;
        }
        return CBIPTransactionDto.builder()
                .number(e.getNumero())
                .importNumber(e.getNumeroImport())
                .importDate(s1 == null ? null : s1.getDateImport())
                .fileReference(s1 == null ? null : s1.getRefFichierCbip())
                .issuer(s1 == null ? null : s1.getEmetteur())
                .transactionTypeCode(e.getCodeTypeTransact())
                .transactionDate(e.getDateTransact())
                .valueDate(e.getDateValeur())
                .accountNumber(e.getNumeroCompte())
                .accountKey(e.getCleCompte())
                .label(e.getLibTransact())
                .amountXaf(e.getMontantXaf())
                .amountEur(e.getMontantEuro())
                .currencyCode(e.getCoddev())
                .direction(e.getSensOperation())
                .status(e.getStatut())
                .error(e.getErreur())
                .build();
    }

    /** CompensationChequeDetail to CompensationItemDto. */
    public static CompensationItemDto toCompensationItemDto(CompensationChequeDetail e) {
        if (e == null) {
            return null;
        }
        return CompensationItemDto.builder()
                .detailId(e.getIdchqdetail())
                .batchId(e.getIdchqglobal())
                .direction(e.getSens())
                .branchCode(e.getCodage())
                .chequeNumber(e.getNumerocheque())
                .amount(e.getMontant())
                .currencyCode(e.getCodedevise())
                .natureCode(e.getNature())
                .drawerRib(e.getRibtireur())
                .drawerName(e.getNomraisonsoctireur())
                .beneficiaryRib(e.getRibbeneficiaire())
                .beneficiaryName(e.getNomraisonsocbenef())
                .presentationDate(e.getDatepresentation())
                .issueDate(e.getDateemission())
                .settlementDate(e.getDatereglement())
                .rejectionReason(e.getMotifrejet())
                .status(e.getEtatlgn())
                .build();
    }

    /** CompensationSessionView to CompensationSessionDto. */
    public static CompensationSessionDto toCompensationSessionDto(CompensationSessionView e) {
        if (e == null) {
            return null;
        }
        return CompensationSessionDto.builder()
                .clearingDate(e.getDtecompense())
                .branchCode(e.getCodage())
                .currencyCode(e.getCoddev())
                .currencyIso(e.getCodisodev())
                .clearingType(e.getTypecompens())
                .status(e.getEtatcomp())
                .balance(e.getSoldebc())
                .chequesPresentedCount(e.getNbreChqPre())
                .chequesPresentedAmount(e.getMontChqPre())
                .chequesReceivedCount(e.getNbreChqRec())
                .chequesReceivedAmount(e.getMontChqRec())
                .billsPresentedCount(e.getNbreEffPre())
                .billsPresentedAmount(e.getMontEffPre())
                .billsReceivedCount(e.getNbreEffRec())
                .billsReceivedAmount(e.getMontEffRec())
                .transfersPresentedCount(e.getNbreVirPre())
                .transfersPresentedAmount(e.getMontVirementPre())
                .transfersReceivedCount(e.getNbreVirRec())
                .transfersReceivedAmount(e.getMontVirementRec())
                .build();
    }

    /** CompensationSession to CompensationStatusDto. */
    public static CompensationStatusDto toCompensationStatusDto(CompensationSession e) {
        if (e == null) {
            return null;
        }
        return CompensationStatusDto.builder()
                .branchCode(e.getCodage())
                .clearingDate(e.getDtecompense())
                .currencyCode(e.getCoddev())
                .clearingType(e.getTypecompens())
                .status(e.getEtatcomp())
                .lastModified(e.getDtemod())
                .build();
    }
}
