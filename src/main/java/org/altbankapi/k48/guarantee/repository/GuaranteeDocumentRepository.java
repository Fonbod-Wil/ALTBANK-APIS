package org.altbankapi.k48.guarantee.repository;


import org.altbankapi.k48.guarantee.entity.GuaranteeDocument;
import org.altbankapi.k48.guarantee.entity.id.GuaranteeDocumentId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link GuaranteeDocument}: documents attached to a guarantee.
 *
 * <ul>
 *   <li>Table: ALTBANK.GARANTIE_DOCUMENT</li>
 *   <li>Primary key: NUMGAR, CODAGE, CODDOC ({@link GuaranteeDocumentId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: GuaranteeDocDto (base table)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface GuaranteeDocumentRepository extends JpaRepository<GuaranteeDocument, GuaranteeDocumentId> {

    /** Documents of one guarantee. */
    List<GuaranteeDocument> findByNumgarAndCodage(String numgar, String codage);
}
