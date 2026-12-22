package org.altbankapi.k48.comex.repository;


import org.altbankapi.k48.comex.entity.DocumentaryCollection;
import org.altbankapi.k48.comex.entity.id.DocumentaryCollectionId;
import org.altbankapi.k48.comex.repository.spec.DocumentaryCollectionSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for {@link DocumentaryCollection}: documentary collections (remises documentaires).
 *
 * <ul>
 *   <li>Table: ALTBANK.TBLREMDOC</li>
 *   <li>Primary key: REFRDOC, CODAGE ({@link DocumentaryCollectionId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: DocumentaryCollectionDto</li>
 *   <li>Filtering: {@link DocumentaryCollectionSpecifications}</li>
 * </ul>
 */
@Repository
public interface DocumentaryCollectionRepository extends JpaRepository<DocumentaryCollection, DocumentaryCollectionId> {
}
