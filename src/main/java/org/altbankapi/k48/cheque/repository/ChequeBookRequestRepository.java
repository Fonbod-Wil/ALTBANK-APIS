package org.altbankapi.k48.cheque.repository;


import org.altbankapi.k48.cheque.entity.ChequeBookRequest;
import org.altbankapi.k48.cheque.entity.id.ChequeBookRequestId;
import org.altbankapi.k48.cheque.repository.spec.ChequeBookRequestSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link ChequeBookRequest}: cheque book requests (demandes de chequier).
 *
 * <ul>
 *   <li>Table: ALTBANK.DEMANDE_CHEQUIER</li>
 *   <li>Primary key: NUMDEMANDE, CODAGE ({@link ChequeBookRequestId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: ChequeBookRequestDto</li>
 *   <li>Filtering: {@link ChequeBookRequestSpecifications}</li>
 * </ul>
 */
@Repository
public interface ChequeBookRequestRepository extends JpaRepository<ChequeBookRequest, ChequeBookRequestId> {

    /** Requests made on one account, latest first. */
    List<ChequeBookRequest> findByNumcpteAndCoddevAndCodageOrderByDtedemandeDesc(String numcpte, String coddev, String codage);
}
