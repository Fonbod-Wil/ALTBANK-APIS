package org.altbankapi.k48.moneyservice.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.altbankapi.k48.moneyservice.dto.request.FlashTransferFilter;
import org.altbankapi.k48.moneyservice.dto.response.FlashTransferDto;
import org.altbankapi.k48.moneyservice.mapper.MoneyserviceMapper;
import org.altbankapi.k48.moneyservice.repository.FlashTransferHistoryRepository;
import org.altbankapi.k48.moneyservice.repository.FlashTransferRepository;
import org.altbankapi.k48.moneyservice.repository.spec.FlashTransferSpecifications;

import java.math.BigDecimal;
import java.util.List;

/** Flash transfers (BQ_DB_FLASH_TRANSFERT) and their archive check. */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FlashTransferService {

    private final FlashTransferRepository transfers;
    private final FlashTransferHistoryRepository history;

    /** One flash transfer by transaction id. */
    public FlashTransferDto getFlashTransfer(BigDecimal transactionId) {
        BigDecimal id = Keys.require(transactionId, "transactionId");
        return MoneyserviceMapper.toFlashTransferDto(transfers.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("FlashTransfer", id)));
    }

    /** Flash transfers carrying one reference number. */
    public List<FlashTransferDto> getByReferenceNumber(String referenceNumber) {
        return transfers.findByReferenceNumber(Keys.require(referenceNumber, "referenceNumber"))
                .stream().map(MoneyserviceMapper::toFlashTransferDto).toList();
    }

    /** Filtered, paged flash transfers (reference, sender phone, beneficiary phone). */
    public PageResponse<FlashTransferDto> searchFlashTransfers(FlashTransferFilter filter, Pageable pageable) {
        return PageResponse.of(transfers.findAll(FlashTransferSpecifications.from(filter), pageable), MoneyserviceMapper::toFlashTransferDto);
    }

    /** True when the transfer has been archived in the history view. */
    public boolean isArchived(BigDecimal transactionId) {
        return !history.findByTransId(Keys.require(transactionId, "transactionId")).isEmpty();
    }
}
