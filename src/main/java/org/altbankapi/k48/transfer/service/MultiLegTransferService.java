package org.altbankapi.k48.transfer.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.transfer.dto.request.MultiLegTransferFilter;
import org.altbankapi.k48.transfer.dto.response.MultiLegTransferDto;
import org.altbankapi.k48.transfer.dto.response.MultiLegTransferLegDto;
import org.altbankapi.k48.transfer.entity.MultiLegTransfer;
import org.altbankapi.k48.transfer.mapper.TransferMapper;
import org.altbankapi.k48.transfer.repository.MultiLegTransferDetailRepository;
import org.altbankapi.k48.transfer.repository.MultiLegTransferRepository;
import org.altbankapi.k48.transfer.repository.spec.MultiLegTransferSpecifications;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/** Multi-leg (bulk) transfers (BQ_DB_VIR) and their legs (BQ_DB_VIR_DETAIL). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MultiLegTransferService {

    private final MultiLegTransferRepository multiLegTransfers;
    private final MultiLegTransferDetailRepository legs;

    /** One multi-leg transfer with all its legs. */
    public MultiLegTransferDto getMultiLegTransfer(BigDecimal transactionId) {
        BigDecimal id = Keys.require(transactionId, "transactionId");
        MultiLegTransfer header = multiLegTransfers.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MultiLegTransfer", id));
        return withLegs(header);
    }

    /** Filtered, paged list; each row carries its legs. */
    public PageResponse<MultiLegTransferDto> searchMultiLegTransfers(MultiLegTransferFilter filter, Pageable pageable) {
        return PageResponse.of(multiLegTransfers.findAll(MultiLegTransferSpecifications.from(filter), pageable), this::withLegs);
    }

    private MultiLegTransferDto withLegs(MultiLegTransfer header) {
        MultiLegTransferDto dto = TransferMapper.toMultiLegTransferDto(header);
        List<MultiLegTransferLegDto> legList = header.getVirMultId() == null ? List.of()
                : legs.findByVirMultIdOrderByIdAsc(header.getVirMultId()).stream()
                        .map(TransferMapper::toMultiLegTransferLegDto).toList();
        dto.setLegs(legList);
        return dto;
    }
}
