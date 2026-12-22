package org.altbankapi.k48.manager.mapper;

import org.altbankapi.k48.manager.dto.response.ManagerDto;
import org.altbankapi.k48.manager.entity.AccountManager;

/**
 * Entity / view row to DTO mapping for the manager module.
 *
 * <p>Static, null-safe and free of any logic: every field is a straight copy of the column the
 * DTO field documents (see the {@code TABLE.COLUMN} comment on each DTO field). Fields that are
 * computed or assembled from other tables are NOT set here; the service fills them in.
 */
public final class ManagerMapper {

    private ManagerMapper() {
    }

    /** AccountManager to ManagerDto. */
    public static ManagerDto toManagerDto(AccountManager e) {
        if (e == null) {
            return null;
        }
        return ManagerDto.builder()
                .code(e.getCodgest())
                .name(e.getNom())
                .email(e.getMail())
                .phone(e.getTelephone())
                .branchCode(e.getCodage())
                .userCode(e.getCoduti())
                .maxAuthorisedAmount(e.getMntMaxAuto())
                .authorisationLimit(e.getMntLimAuto())
                .provisionLimit(e.getMntForProv())
                .discountLimit(e.getMntForPesc())
                .build();
    }
}
