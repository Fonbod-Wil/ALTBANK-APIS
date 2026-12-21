package org.altbankapi.k48.cash.repository;

import org.altbankapi.k48.cash.entity.CashDesk;
import org.altbankapi.k48.cash.entity.id.CashDeskId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link CashDesk}: cash desks (caisses).
 *
 * <ul>
 *   <li>Table: ALTBANK.CAISSE</li>
 *   <li>Primary key: CODCAIS, CODAGE ({@link CashDeskId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CashierPositionDto, CashierSessionDto (desk data)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface CashDeskRepository extends JpaRepository<CashDesk, CashDeskId> {

    /** Cash desks of a branch. */
    List<CashDesk> findByCodageOrderByCodcaisAsc(String codage);

    /** Cash desks of a branch in a given state (ETATCAIS). */
    List<CashDesk> findByCodageAndEtatcaisOrderByCodcaisAsc(String codage, String etatcais);
}
