package org.altbankapi.k48.transfer.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.transfer.dto.request.StandingOrderFilter;
import org.altbankapi.k48.transfer.dto.response.StandingOrderDto;
import org.altbankapi.k48.transfer.entity.StandingOrder;
import org.altbankapi.k48.transfer.entity.Transfer;
import org.altbankapi.k48.transfer.entity.id.StandingOrderId;
import org.altbankapi.k48.transfer.entity.id.TransferId;
import org.altbankapi.k48.transfer.mapper.TransferMapper;
import org.altbankapi.k48.transfer.repository.StandingOrderRepository;
import org.altbankapi.k48.transfer.repository.TransferRepository;
import org.altbankapi.k48.transfer.repository.spec.StandingOrderSpecifications;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Standing orders (VIREMENT_PERMANENT); amount, currency and beneficiary come from the parent VIREMENT row. */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StandingOrderService {

    private final StandingOrderRepository standingOrders;
    private final TransferRepository transfers;

    /** One standing order by (reference, branch). */
    public StandingOrderDto getStandingOrder(String reference, String branchCode) {
        StandingOrderId id = new StandingOrderId(Keys.require(reference, "reference"), Keys.require(branchCode, "branchCode"));
        StandingOrder order = standingOrders.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("StandingOrder", reference + "/" + branchCode));
        return toDto(order);
    }

    /** Filtered, paged standing-order list (branch, status). */
    public PageResponse<StandingOrderDto> searchStandingOrders(StandingOrderFilter filter, Pageable pageable) {
        return PageResponse.of(standingOrders.findAll(StandingOrderSpecifications.from(filter), pageable), this::toDto);
    }

    private StandingOrderDto toDto(StandingOrder order) {
        Transfer parent = transfers.findById(new TransferId(order.getRefvir(), order.getCodage())).orElse(null);
        return TransferMapper.toStandingOrderDto(order, parent);
    }
}
