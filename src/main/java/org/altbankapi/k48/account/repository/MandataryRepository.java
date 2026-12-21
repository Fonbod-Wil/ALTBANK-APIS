package org.altbankapi.k48.account.repository;

import org.altbankapi.k48.account.entity.Mandatary;
import org.altbankapi.k48.account.entity.id.MandataryId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link Mandatary}: account mandataries / signatories (mandataires).
 *
 * <ul>
 *   <li>Table: ALTBANK.MANDATAIRES</li>
 *   <li>Primary key: CODAGE, CODMAND ({@link MandataryId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: SignatureDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface MandataryRepository extends JpaRepository<Mandatary, MandataryId> {

    /** Mandataries of one account. */
    List<Mandatary> findByNumcpteAndCoddevAndCodage(String numcpte, String coddev, String codage);

    /** Mandates held by one customer (CODCLIENT). */
    List<Mandatary> findByCodclient(String codclient);

    /** Mandates granted by one customer (CODMUT). */
    List<Mandatary> findByCodmut(String codmut);
}
