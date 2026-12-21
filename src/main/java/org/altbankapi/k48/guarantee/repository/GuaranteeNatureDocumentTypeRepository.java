package org.altbankapi.k48.guarantee.repository;


import org.altbankapi.k48.guarantee.entity.GuaranteeNatureDocumentType;
import org.altbankapi.k48.guarantee.entity.id.GuaranteeNatureDocumentTypeId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link GuaranteeNatureDocumentType}: document types required per guarantee nature.
 *
 * <ul>
 *   <li>Table: ALTBANK.NATGARANTI_TYPEDOCUMENT</li>
 *   <li>Primary key: CODNATGAR, CODTYPEDOC ({@link GuaranteeNatureDocumentTypeId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: GuaranteeTypeDto (required documents)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface GuaranteeNatureDocumentTypeRepository extends JpaRepository<GuaranteeNatureDocumentType, GuaranteeNatureDocumentTypeId> {

    /** Document types required for one guarantee nature. */
    List<GuaranteeNatureDocumentType> findByCodnatgar(String codnatgar);
}
