package org.altbankapi.k48.termdeposit.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.altbankapi.k48.termdeposit.dto.request.CashCertificateFilter;
import org.altbankapi.k48.termdeposit.dto.response.CashCertificateDto;
import org.altbankapi.k48.termdeposit.entity.id.CashCertificateId;
import org.altbankapi.k48.termdeposit.mapper.TermdepositMapper;
import org.altbankapi.k48.termdeposit.repository.CashCertificateRepository;
import org.altbankapi.k48.termdeposit.repository.spec.CashCertificateSpecifications;

import java.util.List;

/** Cash certificates (BON_DE_CAISSE). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CashCertificateService {

    private final CashCertificateRepository certificates;

    /** One cash certificate (key: number and branch). */
    public CashCertificateDto getCashCertificate(String certificateNumber, String branchCode) {
        CashCertificateId id = new CashCertificateId(Keys.require(certificateNumber, "certificateNumber"), Keys.require(branchCode, "branchCode"));
        return TermdepositMapper.toCashCertificateDto(certificates.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("CashCertificate", id.getNumbc() + "/" + id.getCodage())));
    }

    /** Filtered, paged cash certificates (branch, customer, status, currency). */
    public PageResponse<CashCertificateDto> searchCashCertificates(CashCertificateFilter filter, Pageable pageable) {
        return PageResponse.of(certificates.findAll(CashCertificateSpecifications.from(filter), pageable), TermdepositMapper::toCashCertificateDto);
    }

    /** Cash certificates of one customer, latest execution first. */
    public List<CashCertificateDto> getCustomerCashCertificates(String customerCode) {
        return certificates.findByCodclientOrderByDteexecutionbcDesc(Keys.require(customerCode, "customerCode"))
                .stream().map(TermdepositMapper::toCashCertificateDto).toList();
    }
}
