package org.altbankapi.k48.cash.repository;


import org.altbankapi.k48.cash.entity.CashDeskDay;
import org.altbankapi.k48.cash.entity.id.CashDeskDayId;
import org.altbankapi.k48.cash.repository.spec.CashDeskDaySpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repository for {@link CashDeskDay}: daily cash-desk positions (caisse_jour).
 *
 * <ul>
 *   <li>Table: ALTBANK.CAISSE_JOUR</li>
 *   <li>Primary key: CODCAIS, CODAGE, DTE_COMPTABLE ({@link CashDeskDayId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CashierSessionDto, CashierPositionDto, CashJournalDto</li>
 *   <li>Filtering: {@link CashDeskDaySpecifications}</li>
 * </ul>
 */
@Repository
public interface CashDeskDayRepository extends JpaRepository<CashDeskDay, CashDeskDayId> {

    /** The most recent day of one cash desk. */
    Optional<CashDeskDay> findFirstByCodageAndCodcaisOrderByDteComptableDesc(String codage, String codcais);

    /** Every desk of a branch for one accounting day (pass midnight of the day). */
    List<CashDeskDay> findByCodageAndDteComptableOrderByCodcaisAsc(String codage, LocalDateTime dteComptable);
}
