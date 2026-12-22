package org.altbankapi.k48.comex.repository;


import org.altbankapi.k48.comex.entity.LetterOfCredit;
import org.altbankapi.k48.comex.entity.id.LetterOfCreditId;
import org.altbankapi.k48.comex.repository.spec.LetterOfCreditSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for {@link LetterOfCredit}: documentary credits (letters of credit).
 *
 * <ul>
 *   <li>Table: ALTBANK.TBLCREDOC</li>
 *   <li>Primary key: REFCDOC, CODAGE ({@link LetterOfCreditId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: LetterOfCreditDto</li>
 *   <li>Filtering: {@link LetterOfCreditSpecifications}</li>
 * </ul>
 */
@Repository
public interface LetterOfCreditRepository extends JpaRepository<LetterOfCredit, LetterOfCreditId> {
}
