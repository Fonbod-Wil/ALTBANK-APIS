package org.altbankapi.k48.transfer.repository;


import org.altbankapi.k48.transfer.entity.Transfer;
import org.altbankapi.k48.transfer.entity.id.TransferId;
import org.altbankapi.k48.transfer.repository.spec.TransferSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for {@link Transfer}: transfers (VIREMENT).
 *
 * <ul>
 *   <li>Table: ALTBANK.VIREMENT</li>
 *   <li>Primary key: REFVIR, CODAGE ({@link TransferId})</li>
 *   <li>Access: read and insert (save)</li>
 *   <li>Serves: TransferDto, TransferSummaryDto, TransferResultDto</li>
 *   <li>Filtering: {@link TransferSpecifications}</li>
 * </ul>
 */
@Repository
public interface TransferRepository extends JpaRepository<Transfer, TransferId> {

    /** Transfers debited from one account (CPTEADEBITER), paged. */
    Page<Transfer> findByCpteadebiter(String cpteadebiter, Pageable pageable);

    /**
     * Inserts a new transfer. This is the <b>only</b> write exposed by the repository layer: the VIREMENT row is created by the external-transfer use case.
     * The key (REFVIR, CODAGE) is assigned by the service (REFVIR comes from SEQ_VIREMENT, see {@code TransferSequenceRepository}); because the key is assigned, Spring Data performs a SELECT by key before the INSERT.
     */
    <S extends Transfer> S save(S entity);
}
