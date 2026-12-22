package org.altbankapi.k48.termdeposit.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.altbankapi.k48.termdeposit.dto.request.TermDepositFilter;
import org.altbankapi.k48.termdeposit.dto.response.TermDepositDto;
import org.altbankapi.k48.termdeposit.entity.id.TermDepositId;
import org.altbankapi.k48.termdeposit.mapper.TermdepositMapper;
import org.altbankapi.k48.termdeposit.repository.TermDepositRepository;
import org.altbankapi.k48.termdeposit.repository.TermDepositViewRepository;
import org.altbankapi.k48.termdeposit.repository.spec.TermDepositSpecifications;

import java.util.List;

/** Term deposits (DAT). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TermDepositService {

    private final TermDepositRepository deposits;
    private final TermDepositViewRepository depositViews;

    /** One term deposit with all its columns (key: number and branch). */
    public TermDepositDto getTermDeposit(String depositNumber, String branchCode) {
        TermDepositId id = new TermDepositId(Keys.require(depositNumber, "depositNumber"), Keys.require(branchCode, "branchCode"));
        return TermdepositMapper.toTermDepositDto(deposits.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("TermDeposit", id.getNumdat() + "/" + id.getCodage())));
    }

    /** Filtered, paged term deposits (branch, customer, status, currency). */
    public PageResponse<TermDepositDto> searchTermDeposits(TermDepositFilter filter, Pageable pageable) {
        return PageResponse.of(deposits.findAll(TermDepositSpecifications.from(filter), pageable), TermdepositMapper::toTermDepositDto);
    }

    /** Term deposits of one customer, latest execution first. */
    public List<TermDepositDto> getCustomerTermDeposits(String customerCode) {
        return deposits.findByCodclientOrderByDteexecdatDesc(Keys.require(customerCode, "customerCode"))
                .stream().map(TermdepositMapper::toTermDepositDto).toList();
    }

    /** One term deposit as read from the database view (fewer columns: no customer, type, status). */
    public TermDepositDto getTermDepositFromView(String depositNumber, String branchCode) {
        String number = Keys.require(depositNumber, "depositNumber");
        String branch = Keys.require(branchCode, "branchCode");
        return TermdepositMapper.toTermDepositDto(depositViews.findByNumdat(number, branch).orElseThrow(() ->
                new ResourceNotFoundException("TermDeposit", number + "/" + branch)));
    }

    /** Term deposits of one branch from the database view, paged. */
    public PageResponse<TermDepositDto> getBranchTermDeposits(String branchCode, Pageable pageable) {
        return PageResponse.of(depositViews.findByBranch(Keys.require(branchCode, "branchCode"), pageable), TermdepositMapper::toTermDepositDto);
    }
}
