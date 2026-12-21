package org.altbankapi.k48.customer.repository;


import org.altbankapi.k48.customer.entity.LegalEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for {@link LegalEntity}: legal-entity details of a customer (PERSONNE_MORALE).
 *
 * <ul>
 *   <li>Table: ALTBANK.PERSONNE_MORALE</li>
 *   <li>Primary key: CODMUT (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CustomerDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface LegalEntityRepository extends JpaRepository<LegalEntity, String> {
}
