package org.altbankapi.k48.compensation.repository;


import org.altbankapi.k48.compensation.entity.CompensationSession;
import org.altbankapi.k48.compensation.entity.id.CompensationSessionId;
import org.altbankapi.k48.compensation.repository.spec.CompensationSessionSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository for {@link CompensationSession}: clearing sessions (compensation).
 *
 * <ul>
 *   <li>Table: ALTBANK.COMPENSATION</li>
 *   <li>Primary key: DTECOMPENSE, CODAGE, CODDEV, TYPECOMPENS ({@link CompensationSessionId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CompensationStatusDto</li>
 *   <li>Filtering: {@link CompensationSessionSpecifications}</li>
 * </ul>
 */
@Repository
public interface CompensationSessionRepository extends JpaRepository<CompensationSession, CompensationSessionId> {

    /** The most recent clearing session of a branch in a currency. */
    Optional<CompensationSession> findFirstByCodageAndCoddevOrderByDtecompenseDesc(String codage, String coddev);
}
