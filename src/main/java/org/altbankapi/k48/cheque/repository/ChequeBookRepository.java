package org.altbankapi.k48.cheque.repository;


import org.altbankapi.k48.cheque.entity.ChequeBook;
import org.altbankapi.k48.cheque.repository.spec.ChequeBookSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link ChequeBook}: cheque books (chequiers).
 *
 * <ul>
 *   <li>Table: ALTBANK.CHEQUIER</li>
 *   <li>Primary key: REFCHR (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: ChequeBookDto</li>
 *   <li>Filtering: {@link ChequeBookSpecifications}</li>
 * </ul>
 */
@Repository
public interface ChequeBookRepository extends JpaRepository<ChequeBook, String> {

    /** Cheque books issued on one account (NUMCPTEPER + CODDEV), latest first. */
    List<ChequeBook> findByNumcpteperAndCoddevOrderByDteremisechrDesc(String numcpteper, String coddev);
}
