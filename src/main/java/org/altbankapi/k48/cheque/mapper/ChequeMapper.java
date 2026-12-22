package org.altbankapi.k48.cheque.mapper;

import org.altbankapi.k48.cheque.dto.response.ChequeBookDto;
import org.altbankapi.k48.cheque.dto.response.ChequeBookRequestDto;
import org.altbankapi.k48.cheque.dto.response.ChequeDto;
import org.altbankapi.k48.cheque.dto.response.ChequeOppositionDto;
import org.altbankapi.k48.cheque.dto.response.ChequeRemittanceDto;
import org.altbankapi.k48.cheque.dto.response.ChequeTypeDto;
import org.altbankapi.k48.cheque.dto.response.ReturnedChequeDto;
import org.altbankapi.k48.cheque.entity.Cheque;
import org.altbankapi.k48.cheque.entity.ChequeBook;
import org.altbankapi.k48.cheque.entity.ChequeBookRequest;
import org.altbankapi.k48.cheque.entity.ChequeBookType;
import org.altbankapi.k48.cheque.entity.view.ChequeOppositionView;
import org.altbankapi.k48.cheque.entity.view.ChequeRemittanceView;

/**
 * Entity / view row to DTO mapping for the cheque module.
 *
 * <p>Static, null-safe and free of any logic: every field is a straight copy of the column the
 * DTO field documents (see the {@code TABLE.COLUMN} comment on each DTO field). Fields that are
 * computed or assembled from other tables are NOT set here; the service fills them in.
 */
public final class ChequeMapper {

    private ChequeMapper() {
    }

    /** ChequeBook to ChequeBookDto. */
    public static ChequeBookDto toChequeBookDto(ChequeBook e) {
        if (e == null) {
            return null;
        }
        return ChequeBookDto.builder()
                .reference(e.getRefchr())
                .branchCode(e.getCodage())
                .firstChequeNumber(e.getMinnumchq())
                .lastChequeNumber(e.getMaxnumchq())
                .status(e.getSituationchr())
                .typeReference(e.getReftchr())
                .nature(e.getNatchr())
                .accountNumber(e.getNumcpteper())
                .currencyCode(e.getCoddev())
                .personalisationDate(e.getDtepersochr())
                .deliveryDate(e.getDteremisechr())
                .deliveryFee(e.getFraisremisechr())
                .deliveryTax(e.getTaxeremisechr())
                .requestNumber(e.getNumDemande())
                .build();
    }

    /** ChequeBookRequest to ChequeBookRequestDto. */
    public static ChequeBookRequestDto toChequeBookRequestDto(ChequeBookRequest e) {
        if (e == null) {
            return null;
        }
        return ChequeBookRequestDto.builder()
                .requestNumber(e.getNumdemande())
                .branchCode(e.getCodage())
                .accountNumber(e.getNumcpte())
                .currencyCode(e.getCoddev())
                .status(e.getEtatdem())
                .requestDate(e.getDtedemande())
                .cancellationDate(e.getDteannul())
                .deliveryMode(e.getModemisdispo())
                .commission(e.getCommission())
                .tax(e.getTaxe())
                .address1(e.getAdresse1())
                .address2(e.getAdresse2())
                .address3(e.getAdresse3())
                .build();
    }

    /** Cheque to ChequeDto. */
    public static ChequeDto toChequeDto(Cheque e) {
        if (e == null) {
            return null;
        }
        return ChequeDto.builder()
                .chequeNumber(e.getNumchq())
                .bankCode(e.getCodbnk())
                .branchCode(e.getCodage())
                .currencyCode(e.getCoddev())
                .amount(e.getMontchq())
                .status(e.getSituationchq())
                .statusDate(e.getDtesituation())
                .chequeType(e.getTypeCheque())
                .nature(e.getNatchq())
                .accountNumber(e.getNumcptechq())
                .chequeBookReference(e.getRefchr())
                .issuer(e.getEmetteur())
                .beneficiary(e.getBeneficiairechq())
                .bearerName(e.getNomporteurchq())
                .reasonCode(e.getCodmotif())
                .reason(e.getMotif())
                .certificationDate(e.getDtecertif())
                .build();
    }

    /** ChequeOppositionView to ChequeOppositionDto. */
    public static ChequeOppositionDto toChequeOppositionDto(ChequeOppositionView e) {
        if (e == null) {
            return null;
        }
        return ChequeOppositionDto.builder()
                .chequeNumber(e.getNumchq())
                .bankCode(e.getCodbnk())
                .branchCode(e.getCodage())
                .accountNumber(e.getNumcptechq())
                .currencyCode(e.getCoddev())
                .amount(e.getMontchq())
                .status(e.getSituationchq())
                .previousStatus(e.getSitchqavantopp())
                .oppositionTypeCode(e.getCodtypeoppo())
                .chequeBookReference(e.getRefchr())
                .issuer(e.getEmetteur())
                .statusDate(e.getDtesituation())
                .applicationDate(e.getDateapplication())
                .reason(e.getMotif())
                .build();
    }

    /** ChequeRemittanceView to ChequeRemittanceDto. */
    public static ChequeRemittanceDto toChequeRemittanceDto(ChequeRemittanceView e) {
        if (e == null) {
            return null;
        }
        return ChequeRemittanceDto.builder()
                .slipNumber(e.getNumbordereau())
                .branchCode(e.getCodage())
                .remittanceType(e.getTyperemise())
                .chequeNumber(e.getNumchq())
                .bankCode(e.getCodbnk())
                .counterCode(e.getCodguichet())
                .amount(e.getMontant())
                .currencyCode(e.getCoddev())
                .accountNumber(e.getNumcpte())
                .creditAccount(e.getCpteCrediter())
                .beneficiary(e.getBeneficiaire())
                .issuer(e.getEmetteur())
                .status(e.getEtatchq())
                .outcome(e.getSortchq())
                .accountingDate(e.getDtecomptable())
                .clearingDate(e.getDtecompensation())
                .presentationDate(e.getDtePresentation())
                .build();
    }

    /** ChequeBookType to ChequeTypeDto. */
    public static ChequeTypeDto toChequeTypeDto(ChequeBookType e) {
        if (e == null) {
            return null;
        }
        return ChequeTypeDto.builder()
                .reference(e.getReftchr())
                .branchCode(e.getCodage())
                .label(e.getIntitule())
                .numberOfLeaves(e.getNbrchqchr())
                .requestFee(e.getFraisdemchr())
                .deliveryFee(e.getFraisremchr())
                .currencyCode(e.getCoddev())
                .build();
    }

    /** ChequeRemittanceView to ReturnedChequeDto. */
    public static ReturnedChequeDto toReturnedChequeDto(ChequeRemittanceView e) {
        if (e == null) {
            return null;
        }
        return ReturnedChequeDto.builder()
                .slipNumber(e.getNumbordereau())
                .branchCode(e.getCodage())
                .chequeNumber(e.getNumchq())
                .bankCode(e.getCodbnk())
                .amount(e.getMontant())
                .currencyCode(e.getCoddev())
                .accountNumber(e.getNumcpte())
                .issuer(e.getEmetteur())
                .beneficiary(e.getBeneficiaire())
                .reasonCode(e.getCodmotif())
                .returnDate(e.getDateretourchq())
                .status(e.getEtatchq())
                .outcome(e.getSortchq())
                .build();
    }
}
