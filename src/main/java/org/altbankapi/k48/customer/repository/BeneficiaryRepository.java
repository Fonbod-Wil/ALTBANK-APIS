package org.altbankapi.k48.customer.repository;


import org.altbankapi.k48.customer.entity.Beneficiary;
import org.altbankapi.k48.customer.entity.id.BeneficiaryId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link Beneficiary}: beneficiaries (BK_AYANT_DROIT).
 *
 * <ul>
 *   <li>Table: ALTBANK.BK_AYANT_DROIT</li>
 *   <li>Primary key: CODCLIENT, ID_TIERS ({@link BeneficiaryId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: RelatedPartyDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface BeneficiaryRepository extends JpaRepository<Beneficiary, BeneficiaryId> {

    /** Beneficiaries of one customer. */
    List<Beneficiary> findByCodclient(String codclient);
}
