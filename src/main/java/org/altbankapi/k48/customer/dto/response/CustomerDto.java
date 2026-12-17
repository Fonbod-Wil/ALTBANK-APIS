package org.altbankapi.k48.customer.dto.response;

import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the customer module. Main source: VUE_CLIENT. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDto {

    /** VUE_CLIENT.CODMUT */
    private String customerCode;

    /** VUE_CLIENT.NOMPRENOM */
    private String fullName;

    /** VUE_CLIENT.NOMCLT */
    private String lastName;

    /** VUE_CLIENT.PRENOMCLT */
    private String firstName;

    /** VUE_CLIENT.TYPEMUT */
    private String customerType;

    /** VUE_CLIENT.STATUT */
    private String status;

    /** VUE_CLIENT.CODAGE */
    private String branchCode;

    /** VUE_CLIENT.CODGEST */
    private String managerCode;

    /** VUE_CLIENT.CODCAT */
    private String categoryCode;

    /** VUE_CLIENT.CODACT */
    private String activityCode;

    /** VUE_CLIENT.ADRESSECLT */
    private String address;

    /** VUE_CLIENT.CODEPOSTALCLT */
    private String postalCode;

    /** VUE_CLIENT.REFVILLE */
    private String townCode;

    /** VUE_CLIENT.CODPAYS */
    private String countryCode;

    /** VUE_CLIENT.CODPAYSNAT */
    private String nationalityCode;

    /** VUE_CLIENT.PHONE1CLT */
    private String phone1;

    /** VUE_CLIENT.PHONE2CLT */
    private String phone2;

    /** VUE_CLIENT.E_MAILCLT */
    private String email;

    /** VUE_CLIENT.DTENAIS */
    private LocalDateTime birthDate;

    /** VUE_CLIENT.DTEADHESION */
    private LocalDateTime membershipDate;

    /** VUE_CLIENT.CODPID */
    private String idDocumentType;

    /** VUE_CLIENT.NUMPIECECLT */
    private String idDocumentNumber;

    /** VUE_CLIENT.DTEDELIVPCLT */
    private LocalDateTime idIssueDate;

    /** VUE_CLIENT.LIEUDELIVPCLT */
    private String idIssuePlace;

    /** VUE_CLIENT.DTEVALPIECECLT */
    private LocalDateTime idExpiryDate;

    /** VUE_CLIENT.CODPROF */
    private String professionCode;

    /** VUE_CLIENT.SITUATIONFAMPER */
    private String maritalStatus;

    /** VUE_CLIENT.RESIDENT */
    private String resident;

    /** VUE_CLIENT.NUMREGCOM */
    private String tradeRegisterNumber;

    /** VUE_CLIENT.NUMPATENTE */
    private String taxLicenceNumber;

    /** VUE_CLIENT.CODFORJUR */
    private String legalFormCode;

    /** VUE_CLIENT.INTERDITCHRCLT */
    private String chequeBanned;
}
