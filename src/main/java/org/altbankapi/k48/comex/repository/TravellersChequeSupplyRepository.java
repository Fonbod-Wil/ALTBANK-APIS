package org.altbankapi.k48.comex.repository;


import org.altbankapi.k48.comex.entity.TravellersChequeSupply;
import org.altbankapi.k48.comex.entity.id.TravellersChequeSupplyId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for {@link TravellersChequeSupply}: supplies (stock replenishments) of travellers cheques.
 *
 * <ul>
 *   <li>Table: ALTBANK.TBLAPPROTRAVELCHEQUE</li>
 *   <li>Primary key: REFAPPROTC, CODAGE ({@link TravellersChequeSupplyId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: support (no DTO yet)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface TravellersChequeSupplyRepository extends JpaRepository<TravellersChequeSupply, TravellersChequeSupplyId> {

    /** Supplies of a branch, paged. */
    Page<TravellersChequeSupply> findByCodage(String codage, Pageable pageable);
}
