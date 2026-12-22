package org.altbankapi.k48.termdeposit.repository;


import org.altbankapi.k48.termdeposit.entity.CashCertificate;
import org.altbankapi.k48.termdeposit.entity.id.CashCertificateId;
import org.altbankapi.k48.termdeposit.repository.spec.CashCertificateSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link CashCertificate}: cash certificates (BON_DE_CAISSE).
 *
 * <ul>
 *   <li>Table: ALTBANK.BON_DE_CAISSE</li>
 *   <li>Primary key: NUMBC, CODAGE ({@link CashCertificateId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CashCertificateDto</li>
 *   <li>Filtering: {@link CashCertificateSpecifications}</li>
 * </ul>
 */
@Repository
public interface CashCertificateRepository extends JpaRepository<CashCertificate, CashCertificateId> {

    /** Cash certificates of one customer, latest first. */
    List<CashCertificate> findByCodclientOrderByDteexecutionbcDesc(String codclient);
}
