package org.altbankapi.k48.security.directory;

import org.altbankapi.k48.security.authz.Role;

import java.util.Set;

/** What the core banking system says about a user. {@code branches} may contain "*". */
public record BankIdentity(String userCode, String name, Set<Role> roles, Set<String> branches) {
}
