
package org.altbankapi.k48.common.dto.repository;
 
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.NoRepositoryBean;
 
/**
 * Base contract of every ALT BANK JPA repository: full Spring Data JPA access
 * (find, save, delete, flush) plus Specification queries.
 *
 * <p>These repositories write to the core banking schema. Call save and delete only from a
 * service method annotated with {@code @Transactional}, after the business checks.
 * Entities marked {@code @Immutable} can be inserted and deleted, but changes to an existing
 * row are not written.
 *
 * @param <T>  entity type
 * @param <ID> primary key type
 */
@NoRepositoryBean
public interface JpaRepository<T, ID>
        extends org.springframework.data.jpa.repository.JpaRepository<T, ID>, JpaSpecificationExecutor<T> {
}
 