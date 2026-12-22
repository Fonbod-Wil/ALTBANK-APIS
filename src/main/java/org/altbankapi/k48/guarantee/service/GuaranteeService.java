package org.altbankapi.k48.guarantee.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.guarantee.dto.request.GuaranteeFilter;
import org.altbankapi.k48.guarantee.dto.response.GuaranteeDocDto;
import org.altbankapi.k48.guarantee.dto.response.GuaranteeDto;
import org.altbankapi.k48.guarantee.mapper.GuaranteeMapper;
import org.altbankapi.k48.guarantee.repository.GuaranteeDocumentViewRepository;
import org.altbankapi.k48.guarantee.repository.GuaranteeViewRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Read use cases on guarantees (GARANTIE) and their documents. Lists and details come from the
 * views VUE_GARANTIE / VUE_GARANTIE_DOC, which already carry customer name, nature label and ISO currency.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GuaranteeService {

    private final GuaranteeViewRepository guaranteeViews;
    private final GuaranteeDocumentViewRepository documentViews;

    /** One guarantee by (guarantee number, branch). */
    public GuaranteeDto getGuarantee(String guaranteeNumber, String branchCode) {
        String number = Keys.require(guaranteeNumber, "guaranteeNumber");
        String branch = Keys.require(branchCode, "branchCode");
        return guaranteeViews.findByNumgar(number, branch).map(GuaranteeMapper::toGuaranteeDto)
                .orElseThrow(() -> new ResourceNotFoundException("Guarantee", number + "/" + branch));
    }

    /** Filtered, paged guarantee list (branch, customer, nature, status, currency; all optional). */
    public PageResponse<GuaranteeDto> searchGuarantees(GuaranteeFilter filter, Pageable pageable) {
        return PageResponse.of(guaranteeViews.search(filter, pageable), GuaranteeMapper::toGuaranteeDto);
    }

    /** Documents lodged for one guarantee. */
    public List<GuaranteeDocDto> getGuaranteeDocuments(String guaranteeNumber, String branchCode) {
        String number = Keys.require(guaranteeNumber, "guaranteeNumber");
        String branch = Keys.require(branchCode, "branchCode");
        return documentViews.findByGuarantee(number, branch).stream().map(GuaranteeMapper::toGuaranteeDocDto).toList();
    }
}
