package org.altbankapi.k48.user.repository;


import org.altbankapi.k48.user.entity.BankUser;
import org.altbankapi.k48.user.repository.spec.BankUserSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for {@link BankUser}: bank users (UTILISATEUR).
 *
 * <ul>
 *   <li>Table: ALTBANK.UTILISATEUR</li>
 *   <li>Primary key: CODUTI (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: UserDto</li>
 *   <li>Filtering: {@link BankUserSpecifications}</li>
 * </ul>
 */
@Repository
public interface BankUserRepository extends JpaRepository<BankUser, String> {
}
