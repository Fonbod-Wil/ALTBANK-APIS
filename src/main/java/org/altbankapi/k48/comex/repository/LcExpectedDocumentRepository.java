package org.altbankapi.k48.comex.repository;


import org.altbankapi.k48.comex.entity.LcExpectedDocument;
import org.altbankapi.k48.comex.entity.id.LcExpectedDocumentId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link LcExpectedDocument}: documents expected under a letter of credit.
 *
 * <ul>
 *   <li>Table: ALTBANK.TBLDOCATTCREDOC</li>
 *   <li>Primary key: CODTYPEDOC, REFCDOC, CODAGE ({@link LcExpectedDocumentId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: LcDocumentDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface LcExpectedDocumentRepository extends JpaRepository<LcExpectedDocument, LcExpectedDocumentId> {

    /** Documents expected under one letter of credit. */
    List<LcExpectedDocument> findByRefcdocAndCodageOrderByNumcourAsc(String refcdoc, String codage);
}
