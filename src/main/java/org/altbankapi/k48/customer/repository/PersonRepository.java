package org.altbankapi.k48.customer.repository;


import org.altbankapi.k48.customer.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repository for {@link Person}: natural-person details of a customer (PERSONNE).
 *
 * <ul>
 *   <li>Table: ALTBANK.PERSONNE</li>
 *   <li>Primary key: CODPERS (BigDecimal)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CustomerDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface PersonRepository extends JpaRepository<Person, BigDecimal> {

    /** Person record(s) of one customer. */
    List<Person> findByCodmut(String codmut);
}
