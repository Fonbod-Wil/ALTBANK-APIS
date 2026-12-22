package org.altbankapi.k48.comex.mapper;

import org.altbankapi.k48.comex.dto.response.BillDto;
import org.altbankapi.k48.comex.dto.response.DocumentaryCollectionDto;
import org.altbankapi.k48.comex.dto.response.LcDocumentDto;
import org.altbankapi.k48.comex.dto.response.LetterOfCreditDto;
import org.altbankapi.k48.comex.dto.response.SwiftMessageDto;
import org.altbankapi.k48.comex.dto.response.TravellersChequeDto;
import org.altbankapi.k48.comex.entity.Bill;
import org.altbankapi.k48.comex.entity.DocumentaryCollection;
import org.altbankapi.k48.comex.entity.FreeBill;
import org.altbankapi.k48.comex.entity.LcReceivedDocument;
import org.altbankapi.k48.comex.entity.LetterOfCredit;
import org.altbankapi.k48.comex.entity.SwiftTransfer;
import org.altbankapi.k48.comex.entity.TravellersCheque;
import org.altbankapi.k48.comex.entity.LcExpectedDocument;

/**
 * Entity / view row to DTO mapping for the comex module.
 *
 * <p>Static, null-safe and free of any logic: every field is a straight copy of the column the
 * DTO field documents (see the {@code TABLE.COLUMN} comment on each DTO field). Fields that are
 * computed or assembled from other tables are NOT set here; the service fills them in.
 */
public final class ComexMapper {

    private ComexMapper() {
    }

    /** FreeBill/Bill to BillDto. Not filled here (derived, set by the service): source, reference, billNumber, amount, accountNumber, status, dueDate. Secondary source(s) may be null. */
    public static BillDto toBillDto(FreeBill e, Bill s1) {
        if (e == null) {
            return null;
        }
        return BillDto.builder()
                .branchCode(e.getCodage())
                .currencyCode(e.getCoddev())
                .draweeName(s1 == null ? null : s1.getNomTire())
                .drawerName(s1 == null ? null : s1.getNomTireur())
                .build();
    }

    /** DocumentaryCollection to DocumentaryCollectionDto. */
    public static DocumentaryCollectionDto toDocumentaryCollectionDto(DocumentaryCollection e) {
        if (e == null) {
            return null;
        }
        return DocumentaryCollectionDto.builder()
                .reference(e.getRefrdoc())
                .branchCode(e.getCodage())
                .collectionType(e.getTyperdoc())
                .status(e.getEtatrdoc())
                .settlementStatus(e.getEtatregrdoc())
                .currencyCode(e.getCoddevrdoc())
                .amount(e.getMontrdoc())
                .outstandingAmount(e.getRestreglerrdoc())
                .accountNumber(e.getNumcpte())
                .counterpartyName(e.getNomemetrecrdoc())
                .goodsDescription(e.getDescprodrdoc())
                .openingDate(e.getDteouvrdoc())
                .valueDate(e.getDtevalrdoc())
                .closingDate(e.getDteclordoc())
                .build();
    }

    /** LcReceivedDocument to LcDocumentDto. */
    public static LcDocumentDto toLcDocumentDto(LcReceivedDocument e) {
        if (e == null) {
            return null;
        }
        return LcDocumentDto.builder()
                .documentTypeCode(e.getCodtypedoc())
                .documentType(e.getTypedoc())
                .copiesReceived(e.getNbrexprecu())
                .copiesExpected(e.getNbrexptot())
                .mandatory(e.getObligatoire())
                .compliant(e.getConforme())
                .reservation(e.getReserve())
                .receiptDate(e.getDterecep())
                .build();
    }

    /** LetterOfCredit to LetterOfCreditDto. Not filled here (derived, set by the service): documents. */
    public static LetterOfCreditDto toLetterOfCreditDto(LetterOfCredit e) {
        if (e == null) {
            return null;
        }
        return LetterOfCreditDto.builder()
                .reference(e.getRefcdoc())
                .branchCode(e.getCodage())
                .lcType(e.getTypecdoc())
                .currencyCode(e.getCoddevcdoc())
                .amount(e.getMontcdoc())
                .accountAmount(e.getMontcptecdoc())
                .outstandingAmount(e.getRestreglercdoc())
                .accountNumber(e.getNumcpte())
                .counterpartyName(e.getNomclibencdoc())
                .counterpartyAddress(e.getAdrclibencdoc())
                .confirmed(e.getCredconfirmcdoc())
                .revocable(e.getCredrevocdoc())
                .status(e.getEtatcdoc())
                .settlementStatus(e.getEtatregcdoc())
                .goodsDescription(e.getDescprodcdoc())
                .openingDate(e.getDteouvcdoc())
                .validityDate(e.getDtevalidcdoc())
                .shipmentDeadline(e.getDtelimitexpcdoc())
                .closingDate(e.getDteclocdoc())
                .build();
    }

    /** SwiftTransfer to SwiftMessageDto. */
    public static SwiftMessageDto toSwiftMessageDto(SwiftTransfer e) {
        if (e == null) {
            return null;
        }
        return SwiftMessageDto.builder()
                .operationId(e.getOperationId())
                .debitAmount(e.getDebitAmount())
                .beneficiaryName(e.getBenefName())
                .beneficiaryAddress(e.getBenefAdd())
                .beneficiaryIban(e.getBenefIban())
                .beneficiaryBankName(e.getBenefBankName())
                .beneficiaryBankAddress(e.getBenefBankAdd())
                .beneficiaryRouting(e.getBenefRouting())
                .intermediaryBankName(e.getInterBankName())
                .intermediaryBankSwift(e.getInterBankSwift())
                .rejectionReason(e.getMotifRejet())
                .build();
    }

    /** TravellersCheque to TravellersChequeDto. */
    public static TravellersChequeDto toTravellersChequeDto(TravellersCheque e) {
        if (e == null) {
            return null;
        }
        return TravellersChequeDto.builder()
                .number(e.getNumtc())
                .branchCode(e.getCodage())
                .issuerCode(e.getCodorgtc())
                .status(e.getEtattc())
                .previousStatus(e.getEtatpretc())
                .value(e.getValtc())
                .currencyCode(e.getCoddev())
                .statusDate(e.getDtesittc())
                .supplyReference(e.getRefapprotc())
                .saleReference(e.getRefventetc())
                .purchaseReference(e.getRefachattc())
                .cashDeskCode(e.getCodcais())
                .build();
    }

    /** FreeBill (TBLEFFETLIBRE) to BillDto, source FREE_BILL; drawee / drawer names do not exist on this table. */
    public static BillDto toFreeBillDto(FreeBill e) {
        if (e == null) {
            return null;
        }
        return BillDto.builder()
                .source("FREE_BILL")
                .reference(e.getRefeff())
                .branchCode(e.getCodage())
                .billNumber(e.getNumeff())
                .amount(e.getMonteff())
                .accountNumber(e.getNumcpte())
                .currencyCode(e.getCoddev())
                .status(e.getEtateff())
                .dueDate(e.getDteecheff())
                .build();
    }

    /** Bill (EFFET, domiciled bill) to BillDto, source DOMICILED. */
    public static BillDto toDomiciledBillDto(Bill e) {
        if (e == null) {
            return null;
        }
        return BillDto.builder()
                .source("DOMICILED")
                .reference(e.getNumdomeffet())
                .branchCode(e.getCodage())
                .billNumber(e.getNumeffet())
                .amount(e.getMonteffet())
                .accountNumber(e.getNumcpteTire())
                .currencyCode(e.getCoddev())
                .status(e.getEtateffet())
                .dueDate(e.getEcheanceEffet())
                .draweeName(e.getNomTire())
                .drawerName(e.getNomTireur())
                .build();
    }

    /**
     * LcExpectedDocument (TBLDOCATTCREDOC) to LcDocumentDto. Receipt date, compliance and reservation
     * exist only on received documents and stay null here.
     */
    public static LcDocumentDto toLcDocumentDto(LcExpectedDocument e) {
        if (e == null) {
            return null;
        }
        return LcDocumentDto.builder()
                .documentTypeCode(e.getCodtypedoc())
                .documentType(e.getTypedoc())
                .copiesReceived(e.getNbreexprecu())
                .copiesExpected(e.getNbrexptot())
                .mandatory(e.getObligatoire())
                .build();
    }
}
