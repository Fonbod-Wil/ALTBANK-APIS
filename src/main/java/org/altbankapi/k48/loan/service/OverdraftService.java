package org.altbankapi.k48.loan.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.loan.dto.request.OverdraftFilter;
import org.altbankapi.k48.loan.dto.response.OverdraftDto;
import org.altbankapi.k48.loan.entity.id.OverdraftId;
import org.altbankapi.k48.loan.mapper.LoanMapper;
import org.altbankapi.k48.loan.repository.OverdraftRepository;
import org.altbankapi.k48.loan.repository.spec.OverdraftSpecifications;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Read use cases on authorised overdrafts (DECOUVERT). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OverdraftService {

    private final OverdraftRepository overdrafts;

    /** One overdraft by (reference, branch). */
    public OverdraftDto getOverdraft(String reference, String branchCode) {
        OverdraftId id = new OverdraftId(Keys.require(reference, "reference"), Keys.require(branchCode, "branchCode"));
        return overdrafts.findById(id).map(LoanMapper::toOverdraftDto).orElseThrow(() ->
                new ResourceNotFoundException("Overdraft", id.getRefdec() + "/" + id.getCodage()));
    }

    /** Filtered, paged overdraft list (branch, account, currency, status; all optional). */
    public PageResponse<OverdraftDto> searchOverdrafts(OverdraftFilter filter, Pageable pageable) {
        return PageResponse.of(overdrafts.findAll(OverdraftSpecifications.from(filter), pageable), LoanMapper::toOverdraftDto);
    }

    /** Overdraft history of one account, newest first. */
    public List<OverdraftDto> getAccountOverdrafts(String accountNumber, String currencyCode, String branchCode) {
        return overdrafts.findByNumcpteAndCoddevAndCodageOrderByDtedecDesc(
                        Keys.require(accountNumber, "accountNumber"),
                        Keys.require(currencyCode, "currencyCode"),
                        Keys.require(branchCode, "branchCode"))
                .stream().map(LoanMapper::toOverdraftDto).toList();
    }
}
