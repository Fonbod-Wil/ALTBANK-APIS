package org.altbankapi.k48.cash.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.cash.dto.request.CashOperationFilter;
import org.altbankapi.k48.cash.dto.response.CashOperationDto;
import org.altbankapi.k48.cash.entity.id.CashOperationId;
import org.altbankapi.k48.cash.mapper.CashMapper;
import org.altbankapi.k48.cash.repository.CashOperationRepository;
import org.altbankapi.k48.cash.repository.spec.CashOperationSpecifications;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

/** Cash operations (OPERATIONS_CAISSES). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CashOperationService {

    private final CashOperationRepository cashOperations;

    /** One cash operation by operation code, branch and business day. */
    public CashOperationDto getOperation(String operationCode, String branchCode, LocalDate day) {
        CashOperationId id = new CashOperationId(Keys.require(operationCode, "operationCode"),
                Keys.require(branchCode, "branchCode"), Keys.require(day, "day").atStartOfDay());
        return cashOperations.findById(id).map(CashMapper::toCashOperationDto).orElseThrow(() ->
                new ResourceNotFoundException("Cash operation", id.getCodope() + "/" + id.getCodage() + "/" + day));
    }

    /** Filtered, paged cash operations (branch, desk, type, account, status, period; all optional). */
    public PageResponse<CashOperationDto> searchOperations(CashOperationFilter filter, Pageable pageable) {
        return PageResponse.of(cashOperations.findAll(CashOperationSpecifications.from(filter), pageable),
                CashMapper::toCashOperationDto);
    }

    /** Operations of one cash desk on one business day, paged. */
    public PageResponse<CashOperationDto> getDeskOperations(String branchCode, String cashDeskCode, LocalDate day,
                                                            Pageable pageable) {
        return PageResponse.of(cashOperations.findByCodcaisAndCodageAndDtejour(
                        Keys.require(cashDeskCode, "cashDeskCode"), Keys.require(branchCode, "branchCode"),
                        Keys.require(day, "day").atStartOfDay(), pageable),
                CashMapper::toCashOperationDto);
    }
}
