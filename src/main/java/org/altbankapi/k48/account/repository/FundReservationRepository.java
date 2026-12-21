package org.altbankapi.k48.account.repository;


import org.altbankapi.k48.account.entity.FundReservation;
import org.altbankapi.k48.account.entity.id.FundReservationId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link FundReservation}: reservations of funds on an account.
 *
 * <ul>
 *   <li>Table: ALTBANK.RESERVATION_FOND</li>
 *   <li>Primary key: REF_RESERVATION, CODAGE ({@link FundReservationId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: FundReservationDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface FundReservationRepository extends JpaRepository<FundReservation, FundReservationId> {

    /** Reservations of one account, most recent first. */
    List<FundReservation> findByNumcpteAndCoddevAndCodageOrderByDateReservationDesc(String numcpte, String coddev, String codage);

    /** Reservations of one account in a given state (ETAT_RESERVATION). */
    List<FundReservation> findByNumcpteAndCoddevAndCodageAndEtatReservationOrderByDateReservationDesc(String numcpte, String coddev, String codage, String etatReservation);

    /** Reservations of one customer (CODCLIENT), paged. */
    Page<FundReservation> findByCodclientOrderByDateReservationDesc(String codclient, Pageable pageable);
}
