package org.altbankapi.k48.eod.repository;


import org.altbankapi.k48.eod.entity.InterestScale;
import org.altbankapi.k48.eod.entity.id.InterestScaleId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for {@link InterestScale}: interest scale (ECHELLE_INTERET): daily balances used for interest.
 *
 * <ul>
 *   <li>Table: ALTBANK.ECHELLE_INTERET</li>
 *   <li>Primary key: CODAGE, REFECRITURE, DTEECRITURE, CODOPE, NUMORDRE ({@link InterestScaleId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: support (no DTO yet)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface InterestScaleRepository extends JpaRepository<InterestScale, InterestScaleId> {

    /** Interest-scale lines of one account, latest first, paged. */
    Page<InterestScale> findByNumcpteAndCoddevAndCodageOrderByDteecritureDesc(String numcpte, String coddev, String codage, Pageable pageable);
}
