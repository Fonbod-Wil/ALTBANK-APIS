package org.altbankapi.k48.user.mapper;

import org.altbankapi.k48.user.dto.response.UserDto;
import org.altbankapi.k48.user.entity.BankUser;

/**
 * Entity / view row to DTO mapping for the user module.
 *
 * <p>Static, null-safe and free of any logic: every field is a straight copy of the column the
 * DTO field documents (see the {@code TABLE.COLUMN} comment on each DTO field). Fields that are
 * computed or assembled from other tables are NOT set here; the service fills them in.
 */
public final class UserMapper {

    private UserMapper() {
    }

    /** BankUser to UserDto. */
    public static UserDto toUserDto(BankUser e) {
        if (e == null) {
            return null;
        }
        return UserDto.builder()
                .userCode(e.getCoduti())
                .name(e.getNom())
                .creationDate(e.getDtecreation())
                .accountManager(e.getGestionnaire())
                .suspended(e.getSuspendu())
                .suspensionStart(e.getDtedebsuspension())
                .suspensionEnd(e.getDtefinsuspension())
                .connected(e.getConnecter())
                .language(e.getLangue())
                .defaultBranchCode(e.getCodagedft())
                .build();
    }
}
