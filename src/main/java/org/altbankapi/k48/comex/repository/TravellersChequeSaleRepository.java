package org.altbankapi.k48.comex.repository;


import org.altbankapi.k48.comex.entity.TravellersChequeSale;
import org.altbankapi.k48.comex.entity.id.TravellersChequeSaleId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for {@link TravellersChequeSale}: sales of travellers cheques.
 *
 * <ul>
 *   <li>Table: ALTBANK.TBLVENTETRAVELCHEQUE</li>
 *   <li>Primary key: REFVENTETC, CODAGE ({@link TravellersChequeSaleId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: support (no DTO yet)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface TravellersChequeSaleRepository extends JpaRepository<TravellersChequeSale, TravellersChequeSaleId> {

    /** Sales of a branch, paged. */
    Page<TravellersChequeSale> findByCodage(String codage, Pageable pageable);
}
