package org.altbankapi.k48.guarantee.mapper;

import org.altbankapi.k48.guarantee.dto.response.CautionDto;
import org.altbankapi.k48.guarantee.dto.response.GuaranteeDocDto;
import org.altbankapi.k48.guarantee.dto.response.GuaranteeDto;
import org.altbankapi.k48.guarantee.dto.response.GuaranteeTypeDto;
import org.altbankapi.k48.guarantee.entity.Caution;
import org.altbankapi.k48.guarantee.entity.GuaranteeNature;
import org.altbankapi.k48.guarantee.entity.view.GuaranteeDocumentView;
import org.altbankapi.k48.guarantee.entity.view.GuaranteeView;

/**
 * Entity / view row to DTO mapping for the guarantee module.
 *
 * <p>Static, null-safe and free of any logic: every field is a straight copy of the column the
 * DTO field documents (see the {@code TABLE.COLUMN} comment on each DTO field). Fields that are
 * computed or assembled from other tables are NOT set here; the service fills them in.
 */
public final class GuaranteeMapper {

    private GuaranteeMapper() {
    }

    /** Caution to CautionDto. */
    public static CautionDto toCautionDto(Caution e) {
        if (e == null) {
            return null;
        }
        return CautionDto.builder()
                .cautionNumber(e.getNumcaution())
                .branchCode(e.getCodage())
                .fileNumber(e.getNumdossier())
                .typeReference(e.getReftypecaution())
                .status(e.getEtat())
                .purpose(e.getObjcaution())
                .beneficiary(e.getBencaution())
                .customerCode(e.getCodclt())
                .customerName(e.getNomclient())
                .currencyCode(e.getCoddev())
                .amount(e.getMontcaution())
                .remainingCommitment(e.getEngarestcaution())
                .commissionRate(e.getTauxcomcaution())
                .commission(e.getComcaution())
                .tax(e.getTaxecaution())
                .accountNumber(e.getNumcpte())
                .issueDate(e.getDtecaution())
                .maturityDate(e.getDteechcaution())
                .cancellationDate(e.getDteanncaution())
                .build();
    }

    /** GuaranteeDocumentView to GuaranteeDocDto. */
    public static GuaranteeDocDto toGuaranteeDocDto(GuaranteeDocumentView e) {
        if (e == null) {
            return null;
        }
        return GuaranteeDocDto.builder()
                .guaranteeNumber(e.getNumgar())
                .branchCode(e.getCodage())
                .documentCode(e.getCoddoc())
                .documentReference(e.getRefdoc())
                .documentTypeCode(e.getCodtypedoc())
                .documentTypeLabel(e.getLibtypedoc())
                .build();
    }

    /** GuaranteeView to GuaranteeDto. */
    public static GuaranteeDto toGuaranteeDto(GuaranteeView e) {
        if (e == null) {
            return null;
        }
        return GuaranteeDto.builder()
                .guaranteeNumber(e.getNumgar())
                .branchCode(e.getCodage())
                .customerCode(e.getCodclient())
                .customerName(e.getNomclient())
                .natureCode(e.getCodnatgar())
                .natureLabel(e.getLibnatgar())
                .fileReference(e.getRefdossier())
                .status(e.getSituation())
                .currencyCode(e.getCoddev())
                .currencyIso(e.getCodisodev())
                .amount(e.getMontant())
                .allocatedAmount(e.getMontantaff())
                .currentAmount(e.getMontantact())
                .accountNumber(e.getNumcpte())
                .startDate(e.getDtedebu())
                .executionDate(e.getDteexec())
                .releaseDate(e.getDtelevee())
                .autoRenewal(e.getRenouvauto())
                .build();
    }

    /** GuaranteeNature to GuaranteeTypeDto. */
    public static GuaranteeTypeDto toGuaranteeTypeDto(GuaranteeNature e) {
        if (e == null) {
            return null;
        }
        return GuaranteeTypeDto.builder()
                .natureCode(e.getCodnatgar())
                .label(e.getDesignation())
                .natureType(e.getTypnatgar())
                .origin(e.getProvenance())
                .multiple(e.getMultigar())
                .fileTypeCode(e.getCodtypedos())
                .deductionRate(e.getTauxdedcreance())
                .build();
    }
}
