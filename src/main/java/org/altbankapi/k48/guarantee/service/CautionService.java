package org.altbankapi.k48.guarantee.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.guarantee.dto.request.CautionFilter;
import org.altbankapi.k48.guarantee.dto.response.CautionDto;
import org.altbankapi.k48.guarantee.entity.id.CautionId;
import org.altbankapi.k48.guarantee.mapper.GuaranteeMapper;
import org.altbankapi.k48.guarantee.repository.CautionRepository;
import org.altbankapi.k48.guarantee.repository.spec.CautionSpecifications;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Read use cases on bank sureties (TBLCAUTION). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CautionService {

    private final CautionRepository cautions;

    /** One caution by (caution number, branch). */
    public CautionDto getCaution(String cautionNumber, String branchCode) {
        CautionId id = new CautionId(Keys.require(cautionNumber, "cautionNumber"), Keys.require(branchCode, "branchCode"));
        return cautions.findById(id).map(GuaranteeMapper::toCautionDto).orElseThrow(() ->
                new ResourceNotFoundException("Caution", id.getNumcaution() + "/" + id.getCodage()));
    }

    /** Filtered, paged caution list (branch, customer, status, type; all optional). */
    public PageResponse<CautionDto> searchCautions(CautionFilter filter, Pageable pageable) {
        return PageResponse.of(cautions.findAll(CautionSpecifications.from(filter), pageable), GuaranteeMapper::toCautionDto);
    }

    /** Cautions of one customer (TBLCAUTION.CODCLT), newest first. */
    public List<CautionDto> getCustomerCautions(String customerCode) {
        String code = Keys.require(customerCode, "customerCode");
        return cautions.findByCodcltOrderByDtecautionDesc(code).stream().map(GuaranteeMapper::toCautionDto).toList();
    }

    /** Cautions guaranteeing one account (TBLCAUTION.NUMCPTE), newest first. */
    public List<CautionDto> getAccountCautions(String accountNumber) {
        String number = Keys.require(accountNumber, "accountNumber");
        return cautions.findByNumcpteOrderByDtecautionDesc(number).stream().map(GuaranteeMapper::toCautionDto).toList();
    }
}
