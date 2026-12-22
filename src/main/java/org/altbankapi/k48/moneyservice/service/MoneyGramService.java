package org.altbankapi.k48.moneyservice.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.altbankapi.k48.moneyservice.dto.request.MoneyGramFilter;
import org.altbankapi.k48.moneyservice.dto.response.MoneyGramTxDto;
import org.altbankapi.k48.moneyservice.entity.id.MoneyGramOperationId;
import org.altbankapi.k48.moneyservice.mapper.MoneyserviceMapper;
import org.altbankapi.k48.moneyservice.repository.MoneyGramOperationRepository;
import org.altbankapi.k48.moneyservice.repository.spec.MoneyGramOperationSpecifications;

/** MoneyGram operations (OPERATION_MONEYGRAM). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MoneyGramService {

    private final MoneyGramOperationRepository operations;

    /** One MoneyGram operation (key: reference and branch). */
    public MoneyGramTxDto getOperation(String reference, String branchCode) {
        MoneyGramOperationId id = new MoneyGramOperationId(Keys.require(reference, "reference"), Keys.require(branchCode, "branchCode"));
        return MoneyserviceMapper.toMoneyGramTxDto(operations.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("MoneyGramOperation", id.getRefopemng() + "/" + id.getCodage())));
    }

    /** Filtered, paged MoneyGram operations (branch, status, day range). */
    public PageResponse<MoneyGramTxDto> searchOperations(MoneyGramFilter filter, Pageable pageable) {
        return PageResponse.of(operations.findAll(MoneyGramOperationSpecifications.from(filter), pageable), MoneyserviceMapper::toMoneyGramTxDto);
    }
}
