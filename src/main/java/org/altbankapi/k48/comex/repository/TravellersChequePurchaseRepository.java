package org.altbankapi.k48.comex.repository;


import org.altbankapi.k48.comex.entity.TravellersChequePurchase;
import org.altbankapi.k48.comex.entity.id.TravellersChequePurchaseId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for {@link TravellersChequePurchase}: purchases of travellers cheques.
 *
 * <ul>
 *   <li>Table: ALTBANK.TBLACHATTRAVELCHEQUE</li>
 *   <li>Primary key: REFACHATTC, CODAGE ({@link TravellersChequePurchaseId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: support (no DTO yet)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface TravellersChequePurchaseRepository extends JpaRepository<TravellersChequePurchase, TravellersChequePurchaseId> {

    /** Purchases of a branch, paged. */
    Page<TravellersChequePurchase> findByCodage(String codage, Pageable pageable);
}
