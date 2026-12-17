package org.altbankapi.k48.user.dto.response;

import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the user module. Main source: UTILISATEUR. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

    /** UTILISATEUR.CODUTI */
    private String userCode;

    /** UTILISATEUR.NOM */
    private String name;

    /** UTILISATEUR.DTECREATION */
    private LocalDateTime creationDate;

    /** UTILISATEUR.GESTIONNAIRE */
    private String accountManager;

    /** UTILISATEUR.SUSPENDU */
    private String suspended;

    /** UTILISATEUR.DTEDEBSUSPENSION */
    private LocalDateTime suspensionStart;

    /** UTILISATEUR.DTEFINSUSPENSION */
    private LocalDateTime suspensionEnd;

    /** UTILISATEUR.CONNECTER */
    private String connected;

    /** UTILISATEUR.LANGUE */
    private String language;

    /** UTILISATEUR.CODAGEDFT */
    private String defaultBranchCode;
}
