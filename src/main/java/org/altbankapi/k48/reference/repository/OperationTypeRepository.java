package org.altbankapi.k48.reference.repository;


import org.altbankapi.k48.reference.entity.OperationType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link OperationType}: operation types (TYPE_OPERATION).
 *
 * <ul>
 *   <li>Table: ALTBANK.TYPE_OPERATION</li>
 *   <li>Primary key: CODTYPEOPE (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: OperationTypeDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface OperationTypeRepository extends JpaRepository<OperationType, String> {

    /** All operation types (small reference table). */
    List<OperationType> findAllByOrderByCodtypeopeAsc();
}
