package org.altbankapi.k48.account.repository;


import org.altbankapi.k48.account.entity.LedgerEntry;
import org.altbankapi.k48.account.entity.id.LedgerEntryId;
import org.altbankapi.k48.account.repository.spec.LedgerEntrySpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

/**
 * Repository for {@link LedgerEntry}: accounting ledger lines (HISTORIQUE): the movements of an account.
 *
 * <ul>
 *   <li>Table: ALTBANK.HISTORIQUE</li>
 *   <li>Primary key: DTEECRITURE, CODOPE, CODAGE, NUMORDRE ({@link LedgerEntryId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: MovementDto, StatementDto</li>
 *   <li>Filtering: {@link LedgerEntrySpecifications}</li>
 * </ul>
 */
@Repository
public interface LedgerEntryRepository extends JpaRepository<LedgerEntry, LedgerEntryId> {

    /** The latest movement of an account. */
    Optional<LedgerEntry> findFirstByNumcpteAndCoddevAndCodageOrderByDteecritureDescNumordreDesc(String numcpte, String coddev, String codage);

    /**
     * Sum of MONTANT_DEBIT for one account over [fromDate, toDate) (toDate exclusive). Null when there are no rows;
     * use {@link #totalDebit} when a zero is preferable.
     */
    @Query("""
            select sum(l.montantDebit) from LedgerEntry l
             where l.numcpte = :numcpte and l.coddev = :coddev and l.codage = :codage
               and l.dteecriture >= :fromDate and l.dteecriture < :toDate
            """)
    BigDecimal sumDebit(@Param("numcpte") String numcpte, @Param("coddev") String coddev,
                        @Param("codage") String codage, @Param("fromDate") LocalDateTime fromDate,
                        @Param("toDate") LocalDateTime toDate);

    /**
     * Sum of MONTANT_CREDIT for one account over [fromDate, toDate) (toDate exclusive). Null when there are no rows;
     * use {@link #totalCredit} when a zero is preferable.
     */
    @Query("""
            select sum(l.montantCredit) from LedgerEntry l
             where l.numcpte = :numcpte and l.coddev = :coddev and l.codage = :codage
               and l.dteecriture >= :fromDate and l.dteecriture < :toDate
            """)
    BigDecimal sumCredit(@Param("numcpte") String numcpte, @Param("coddev") String coddev,
                         @Param("codage") String codage, @Param("fromDate") LocalDateTime fromDate,
                         @Param("toDate") LocalDateTime toDate);

    /** Same as {@link #sumDebit} but returns {@link BigDecimal#ZERO} when there are no rows. */
    default BigDecimal totalDebit(String numcpte, String coddev, String codage,
                                  LocalDateTime fromDate, LocalDateTime toDate) {
        BigDecimal v = sumDebit(numcpte, coddev, codage, fromDate, toDate);
        return v == null ? BigDecimal.ZERO : v;
    }

    /** Same as {@link #sumCredit} but returns {@link BigDecimal#ZERO} when there are no rows. */
    default BigDecimal totalCredit(String numcpte, String coddev, String codage,
                                   LocalDateTime fromDate, LocalDateTime toDate) {
        BigDecimal v = sumCredit(numcpte, coddev, codage, fromDate, toDate);
        return v == null ? BigDecimal.ZERO : v;
    }
}
