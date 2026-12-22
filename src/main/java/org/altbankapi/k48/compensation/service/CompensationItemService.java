package org.altbankapi.k48.compensation.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.compensation.dto.response.CompensationItemDto;
import org.altbankapi.k48.compensation.mapper.CompensationMapper;
import org.altbankapi.k48.compensation.repository.CompensationChequeDetailRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/** Cheque lines of the clearing batches (CPENS_CHEQUEDETAIL). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CompensationItemService {

    private final CompensationChequeDetailRepository details;

    /** One clearing line by its identifier. */
    public CompensationItemDto getItem(BigDecimal detailId) {
        BigDecimal id = Keys.require(detailId, "detailId");
        return details.findById(id).map(CompensationMapper::toCompensationItemDto)
                .orElseThrow(() -> new ResourceNotFoundException("Clearing item", id));
    }

    /** Lines of one batch, ordered by cheque number. */
    public List<CompensationItemDto> getBatchItems(BigDecimal batchId) {
        return details.findByIdchqglobalOrderByNumerochequeAsc(Keys.require(batchId, "batchId"))
                .stream().map(CompensationMapper::toCompensationItemDto).toList();
    }

    /** Lines of one branch, paged. */
    public PageResponse<CompensationItemDto> getBranchItems(String branchCode, Pageable pageable) {
        return PageResponse.of(details.findByCodage(Keys.require(branchCode, "branchCode"), pageable),
                CompensationMapper::toCompensationItemDto);
    }

    /** Lines in one line state (ETATLGN), paged. */
    public PageResponse<CompensationItemDto> getItemsByState(String state, Pageable pageable) {
        return PageResponse.of(details.findByEtatlgn(Keys.require(state, "state"), pageable),
                CompensationMapper::toCompensationItemDto);
    }
}
