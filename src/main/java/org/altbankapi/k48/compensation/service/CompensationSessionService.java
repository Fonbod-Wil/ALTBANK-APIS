package org.altbankapi.k48.compensation.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.compensation.dto.request.CompensationSessionFilter;
import org.altbankapi.k48.compensation.dto.response.CompensationSessionDto;
import org.altbankapi.k48.compensation.dto.response.CompensationStatusDto;
import org.altbankapi.k48.compensation.mapper.CompensationMapper;
import org.altbankapi.k48.compensation.repository.CompensationSessionRepository;
import org.altbankapi.k48.compensation.repository.CompensationSessionViewRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Clearing (compensation) sessions: totals per session and the latest status of a branch. */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CompensationSessionService {

    private final CompensationSessionViewRepository sessionViews;
    private final CompensationSessionRepository sessions;

    /** Filtered, paged clearing sessions with their totals (branch, currency, type, status, period; all optional). */
    public PageResponse<CompensationSessionDto> searchSessions(CompensationSessionFilter filter, Pageable pageable) {
        return PageResponse.of(sessionViews.search(filter, pageable), CompensationMapper::toCompensationSessionDto);
    }

    /** Most recent clearing session of a branch and currency, as a status. */
    public CompensationStatusDto getLatestStatus(String branchCode, String currencyCode) {
        String branch = Keys.require(branchCode, "branchCode");
        String currency = Keys.require(currencyCode, "currencyCode");
        return sessions.findFirstByCodageAndCoddevOrderByDtecompenseDesc(branch, currency)
                .map(CompensationMapper::toCompensationStatusDto)
                .orElseThrow(() -> new ResourceNotFoundException("Clearing session", branch + "/" + currency));
    }
}
