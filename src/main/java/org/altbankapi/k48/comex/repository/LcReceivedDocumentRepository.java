package org.altbankapi.k48.comex.repository;


import org.altbankapi.k48.comex.entity.LcReceivedDocument;
import org.altbankapi.k48.comex.entity.id.LcReceivedDocumentId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link LcReceivedDocument}: documents received under a letter of credit.
 *
 * <ul>
 *   <li>Table: ALTBANK.TBLDOCRECUCREDOC</li>
 *   <li>Primary key: CODTYPEDOC, REFCDOC, CODAGE, DTERECEP ({@link LcReceivedDocumentId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: LcDocumentDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface LcReceivedDocumentRepository extends JpaRepository<LcReceivedDocument, LcReceivedDocumentId> {

    /** Documents received under one letter of credit, latest first. */
    List<LcReceivedDocument> findByRefcdocAndCodageOrderByDterecepDesc(String refcdoc, String codage);
}
