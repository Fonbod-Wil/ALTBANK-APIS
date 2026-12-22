package org.altbankapi.k48.cheque.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.cheque.dto.request.ChequeBookRequestFilter;
import org.altbankapi.k48.cheque.dto.response.ChequeBookRequestDto;
import org.altbankapi.k48.cheque.entity.id.ChequeBookRequestId;
import org.altbankapi.k48.cheque.mapper.ChequeMapper;
import org.altbankapi.k48.cheque.repository.ChequeBookRequestRepository;
import org.altbankapi.k48.cheque.repository.spec.ChequeBookRequestSpecifications;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Cheque book requests (DEMANDE_CHEQUIER). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ChequeBookRequestService {

    private final ChequeBookRequestRepository requests;

    /** One request by request number and branch. */
    public ChequeBookRequestDto getRequest(String requestNumber, String branchCode) {
        ChequeBookRequestId id = new ChequeBookRequestId(
                Keys.require(requestNumber, "requestNumber"), Keys.require(branchCode, "branchCode"));
        return requests.findById(id).map(ChequeMapper::toChequeBookRequestDto).orElseThrow(() ->
                new ResourceNotFoundException("Cheque book request", id.getNumdemande() + "/" + id.getCodage()));
    }

    /** Filtered, paged request list (branch, account, status; all optional). */
    public PageResponse<ChequeBookRequestDto> searchRequests(ChequeBookRequestFilter filter, Pageable pageable) {
        return PageResponse.of(requests.findAll(ChequeBookRequestSpecifications.from(filter), pageable),
                ChequeMapper::toChequeBookRequestDto);
    }

    /** Requests of one account (number, currency, branch), newest first. */
    public List<ChequeBookRequestDto> getAccountRequests(String accountNumber, String currencyCode, String branchCode) {
        return requests.findByNumcpteAndCoddevAndCodageOrderByDtedemandeDesc(
                        Keys.require(accountNumber, "accountNumber"), Keys.require(currencyCode, "currencyCode"),
                        Keys.require(branchCode, "branchCode"))
                .stream().map(ChequeMapper::toChequeBookRequestDto).toList();
    }
}
