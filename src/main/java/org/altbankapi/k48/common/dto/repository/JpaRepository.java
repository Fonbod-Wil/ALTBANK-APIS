package org.altbankapi.k48.common.dto.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.Repository;

import java.util.Optional;

/**
 * Base contract of every ALT BANK JPA repository.
 *
 * <p>The ALTBANK schema is the core banking system of record. An API repository must therefore
 * expose <b>reads only</b>: this interface deliberately extends the marker {@link Repository}
 * (not {@code JpaRepository}) so that {@code save}, {@code saveAll}, {@code delete} and
 * {@code deleteAll} do not exist on any repository. Only the methods below are exposed; Spring Data
 * routes them to {@code SimpleJpaRepository}.
 *
 * <p>There is also no unpaged {@code findAll()}: tables such as HISTORIQUE or OPERATIONS_CAISSES
 * hold millions of rows. Small reference tables expose an explicit
 * {@code findAllByOrderBy...()} method instead.
 *
 * <p>{@link JpaSpecificationExecutor} adds filtered queries (see each module's
 * {@code repository.spec} package). The one writable entity, {@code Transfer}, re-declares
 * {@code save} on its own repository.
 *
 * <p>Defence in depth: the database account used for read modules should hold SELECT privileges only.
 *
 * @param <T>  entity type
 * @param <ID> primary key type (an {@code @IdClass} type for composite keys)
 */
@NoRepositoryBean
public interface JpaRepository<T, ID> extends Repository<T, ID>, JpaSpecificationExecutor<T> {

    Optional<T> findById(ID id);

    boolean existsById(ID id);

    Page<T> findAll(Pageable pageable);

    long count();
}
