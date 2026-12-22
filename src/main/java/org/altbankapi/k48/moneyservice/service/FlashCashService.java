package org.altbankapi.k48.moneyservice.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.altbankapi.k48.moneyservice.dto.request.FlashCashDouaneFilter;
import org.altbankapi.k48.moneyservice.dto.request.FlashCashFilter;
import org.altbankapi.k48.moneyservice.dto.response.FlashCashDouaneDto;
import org.altbankapi.k48.moneyservice.dto.response.FlashCashStockDto;
import org.altbankapi.k48.moneyservice.dto.response.FlashCashTxDto;
import org.altbankapi.k48.moneyservice.mapper.MoneyserviceMapper;
import org.altbankapi.k48.moneyservice.repository.FlashCashCustomsRepository;
import org.altbankapi.k48.moneyservice.repository.FlashCashRepository;
import org.altbankapi.k48.moneyservice.repository.FlashCashStockViewRepository;
import org.altbankapi.k48.moneyservice.repository.spec.FlashCashCustomsSpecifications;
import org.altbankapi.k48.moneyservice.repository.spec.FlashCashSpecifications;

import java.util.List;

/** Flash Cash vouchers: coupon stock (view), coupon transactions (FLASH_CASH) and customs vouchers. */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FlashCashService {

    private final FlashCashRepository flashCash;
    private final FlashCashStockViewRepository stock;
    private final FlashCashCustomsRepository customs;

    /** Filtered, paged coupon stock with current state (branch, status, currency). */
    public PageResponse<FlashCashStockDto> searchStock(FlashCashFilter filter, Pageable pageable) {
        return PageResponse.of(stock.search(filter, pageable), MoneyserviceMapper::toFlashCashStockDto);
    }

    /** Every coupon of one Flash Cash number. */
    public List<FlashCashTxDto> getByNumber(String number) {
        return flashCash.findByNumfc(Keys.require(number, "number")).stream().map(MoneyserviceMapper::toFlashCashTxDto).toList();
    }

    /** Filtered, paged Flash Cash transactions. */
    public PageResponse<FlashCashTxDto> searchTransactions(FlashCashFilter filter, Pageable pageable) {
        return PageResponse.of(flashCash.findAll(FlashCashSpecifications.from(filter), pageable), MoneyserviceMapper::toFlashCashTxDto);
    }

    /** One customs voucher by number. */
    public FlashCashDouaneDto getCustomsVoucher(String number) {
        String id = Keys.require(number, "number");
        return MoneyserviceMapper.toFlashCashDouaneDto(customs.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("FlashCashCustoms", id)));
    }

    /** Filtered, paged customs vouchers. */
    public PageResponse<FlashCashDouaneDto> searchCustomsVouchers(FlashCashDouaneFilter filter, Pageable pageable) {
        return PageResponse.of(customs.findAll(FlashCashCustomsSpecifications.from(filter), pageable), MoneyserviceMapper::toFlashCashDouaneDto);
    }
}
