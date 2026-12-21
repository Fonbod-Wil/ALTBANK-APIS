package org.altbankapi.k48.guarantee.repository;


import org.altbankapi.k48.guarantee.entity.GuaranteeNature;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link GuaranteeNature}: guarantee natures (parameter table).
 *
 * <ul>
 *   <li>Table: ALTBANK.NATURE_GARANTI</li>
 *   <li>Primary key: CODNATGAR (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: GuaranteeTypeDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface GuaranteeNatureRepository extends JpaRepository<GuaranteeNature, String> {

    /** All guarantee natures (small parameter table). */
    List<GuaranteeNature> findAllByOrderByCodnatgarAsc();
}
