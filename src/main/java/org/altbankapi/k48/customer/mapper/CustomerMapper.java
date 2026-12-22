package org.altbankapi.k48.customer.mapper;

import org.altbankapi.k48.customer.entity.Guardian;
import org.altbankapi.k48.customer.entity.Beneficiary;
import org.altbankapi.k48.customer.entity.Spouse;
import org.altbankapi.k48.account.entity.AccountOpposition;
import org.altbankapi.k48.customer.dto.response.CustomerDto;
import org.altbankapi.k48.customer.dto.response.CustomerSummaryDto;
import org.altbankapi.k48.customer.dto.response.OppositionDto;
import org.altbankapi.k48.customer.dto.response.RelatedPartyDto;
import org.altbankapi.k48.customer.entity.CustomerOpposition;
import org.altbankapi.k48.customer.entity.Director;
import org.altbankapi.k48.customer.entity.Shareholder;
import org.altbankapi.k48.customer.entity.view.ClientView;

/**
 * Entity / view row to DTO mapping for the customer module.
 *
 * <p>Static, null-safe and free of any logic: every field is a straight copy of the column the
 * DTO field documents (see the {@code TABLE.COLUMN} comment on each DTO field). Fields that are
 * computed or assembled from other tables are NOT set here; the service fills them in.
 */
public final class CustomerMapper {

    private CustomerMapper() {
    }

    /** ClientView to CustomerDto. */
    public static CustomerDto toCustomerDto(ClientView e) {
        if (e == null) {
            return null;
        }
        return CustomerDto.builder()
                .customerCode(e.getCodmut())
                .fullName(e.getNomprenom())
                .lastName(e.getNomclt())
                .firstName(e.getPrenomclt())
                .customerType(e.getTypemut())
                .status(e.getStatut())
                .branchCode(e.getCodage())
                .managerCode(e.getCodgest())
                .categoryCode(e.getCodcat())
                .activityCode(e.getCodact())
                .address(e.getAdresseclt())
                .postalCode(e.getCodepostalclt())
                .townCode(e.getRefville())
                .countryCode(e.getCodpays())
                .nationalityCode(e.getCodpaysnat())
                .phone1(e.getPhone1clt())
                .phone2(e.getPhone2clt())
                .email(e.getEMailclt())
                .birthDate(e.getDtenais())
                .membershipDate(e.getDteadhesion())
                .idDocumentType(e.getCodpid())
                .idDocumentNumber(e.getNumpiececlt())
                .idIssueDate(e.getDtedelivpclt())
                .idIssuePlace(e.getLieudelivpclt())
                .idExpiryDate(e.getDtevalpiececlt())
                .professionCode(e.getCodprof())
                .maritalStatus(e.getSituationfamper())
                .resident(e.getResident())
                .tradeRegisterNumber(e.getNumregcom())
                .taxLicenceNumber(e.getNumpatente())
                .legalFormCode(e.getCodforjur())
                .chequeBanned(e.getInterditchrclt())
                .build();
    }

    /** ClientView to CustomerSummaryDto. */
    public static CustomerSummaryDto toCustomerSummaryDto(ClientView e) {
        if (e == null) {
            return null;
        }
        return CustomerSummaryDto.builder()
                .customerCode(e.getCodmut())
                .fullName(e.getNomprenom())
                .customerType(e.getTypemut())
                .status(e.getStatut())
                .branchCode(e.getCodage())
                .managerCode(e.getCodgest())
                .phone(e.getPhone1clt())
                .email(e.getEMailclt())
                .build();
    }

    /** Customer-level opposition (OPPO_MUT); it may target one account (NUMCPTE, CODDEVCPTE). */
    public static OppositionDto toOppositionDto(CustomerOpposition e) {
        if (e == null) {
            return null;
        }
        return OppositionDto.builder()
                .scope("CUSTOMER")
                .reference(e.getRefoppclt())
                .branchCode(e.getCodage())
                .customerCode(e.getCodmut())
                .accountNumber(e.getNumcpte())
                .currencyCode(e.getCoddevcpte())
                .oppositionDate(e.getDteoppomut())
                .reason(e.getMotoppomut())
                .direction(e.getSensoppo())
                .typeCode(e.getCodtypeopp())
                .build();
    }

    /** Account-level opposition (OPPO_CPTE). The table carries no customer code. */
    public static OppositionDto toOppositionDto(AccountOpposition e) {
        if (e == null) {
            return null;
        }
        return OppositionDto.builder()
                .scope("ACCOUNT")
                .reference(e.getRefoppocpte())
                .branchCode(e.getCodage())
                .accountNumber(e.getNumcpte())
                .currencyCode(e.getCoddev())
                .oppositionDate(e.getDteoppocpte())
                .reason(e.getMotoppocpte())
                .direction(e.getSens())
                .typeCode(e.getCodtypeopp())
                .build();
    }

    /** BK_CONJOINT row. */
    public static RelatedPartyDto toRelatedPartyDto(Spouse e) {
        return e == null ? null : RelatedPartyDto.builder()
                .customerCode(e.getCodclient()).relationType("SPOUSE").partyId(e.getIdTiers()).build();
    }

    /** BK_AYANT_DROIT row. */
    public static RelatedPartyDto toRelatedPartyDto(Beneficiary e) {
        return e == null ? null : RelatedPartyDto.builder()
                .customerCode(e.getCodclient()).relationType("BENEFICIARY").partyId(e.getIdTiers()).build();
    }

    /** BK_TUTEUR row. */
    public static RelatedPartyDto toRelatedPartyDto(Guardian e) {
        return e == null ? null : RelatedPartyDto.builder()
                .customerCode(e.getCodclient()).relationType("GUARDIAN").partyId(e.getIdTiers()).build();
    }

    /** BK_DIRIGEANT row. */
    public static RelatedPartyDto toRelatedPartyDto(Director e) {
        return e == null ? null : RelatedPartyDto.builder()
                .customerCode(e.getCodclient()).relationType("DIRECTOR").partyId(e.getIdTiers())
                .director(e.getDirector()).build();
    }

    /** BK_ACTIONNAIRE row; shareholders have no party id. */
    public static RelatedPartyDto toRelatedPartyDto(Shareholder e) {
        return e == null ? null : RelatedPartyDto.builder()
                .customerCode(e.getCodclient()).relationType("SHAREHOLDER")
                .shareholderReference(e.getRefactionnaire()).name(e.getNom()).address(e.getAdresse())
                .countryCode(e.getCodpays()).numberOfShares(e.getNbrepart()).shareValue(e.getValeurpart())
                .position(e.getFonction()).build();
    }
}
