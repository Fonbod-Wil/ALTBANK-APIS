package org.altbankapi.k48.security.directory;

import java.util.Optional;

public interface UserDirectory {

    /** Empty when the user does not exist, is suspended or has no API role. */
    Optional<BankIdentity> findActive(String userCode);
}
