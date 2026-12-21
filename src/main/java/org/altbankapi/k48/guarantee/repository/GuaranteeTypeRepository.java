package org.altbankapi.k48.guarantee.repository;


import org.altbankapi.k48.guarantee.entity.GuaranteeType;
import org.altbankapi.k48.guarantee.entity.id.GuaranteeTypeId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link GuaranteeType}: guarantee types (parameter table).
 *
 * <ul>
 *   <li>Table: ALTBANK.TYPE_GARANTI</li>
 *   <li>Primary key: CODTYPE_GAR, CODAGE ({@link GuaranteeTypeId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: GuaranteeTypeDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface GuaranteeTypeRepository extends JpaRepository<GuaranteeType, GuaranteeTypeId> {

    /** Guarantee types of a branch. */
    List<GuaranteeType> findByCodage(String codage);
}
