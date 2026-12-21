package org.altbankapi.k48.customer.repository;


import org.altbankapi.k48.customer.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for {@link Customer}: customers (MUTUALISTES, the customer master).
 *
 * <ul>
 *   <li>Table: ALTBANK.MUTUALISTES</li>
 *   <li>Primary key: CODMUT (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CustomerDto (base table; lists use ClientViewRepository)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, String> {

    /** Customers of a branch, paged. */
    Page<Customer> findByCodage(String codage, Pageable pageable);

    /** Customers of an account manager, paged. */
    Page<Customer> findByCodgest(String codgest, Pageable pageable);
}
