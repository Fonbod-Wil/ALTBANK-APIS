package org.altbankapi.k48.compensation.repository;

import org.altbankapi.k48.compensation.entity.CbipImport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Repository for {@link CbipImport}: CBIP import headers (HISTO_CBIP).
 *
 * <ul>
 *   <li>Table: ALTBANK.HISTO_CBIP</li>
 *   <li>Primary key: NUMERO_IMPORT (BigDecimal)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CBIPTransactionDto (import date)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface CbipImportRepository extends JpaRepository<CbipImport, BigDecimal> {

    /** The most recent CBIP import. */
    Optional<CbipImport> findFirstByOrderByDateImportDesc();

    /** Imports of one CBIP file reference. */
    List<CbipImport> findByRefFichierCbip(String refFichierCbip);
}
