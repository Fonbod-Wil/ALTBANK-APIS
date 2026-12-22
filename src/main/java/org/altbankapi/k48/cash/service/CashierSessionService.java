package org.altbankapi.k48.cash.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.cash.dto.request.CashOperationFilter;
import org.altbankapi.k48.cash.dto.request.CashierSessionFilter;
import org.altbankapi.k48.cash.dto.response.CashJournalDto;
import org.altbankapi.k48.cash.dto.response.CashOperationDto;
import org.altbankapi.k48.cash.dto.response.CashierPositionDto;
import org.altbankapi.k48.cash.dto.response.CashierSessionDto;
import org.altbankapi.k48.cash.entity.CashDesk;
import org.altbankapi.k48.cash.entity.CashDeskDay;
import org.altbankapi.k48.cash.entity.CashOperation;
import org.altbankapi.k48.cash.entity.id.CashDeskId;
import org.altbankapi.k48.cash.mapper.CashMapper;
import org.altbankapi.k48.cash.repository.CashDeskDayRepository;
import org.altbankapi.k48.cash.repository.CashDeskRepository;
import org.altbankapi.k48.cash.repository.CashOperationRepository;
import org.altbankapi.k48.cash.repository.spec.CashDeskDaySpecifications;
import org.altbankapi.k48.cash.repository.spec.CashOperationSpecifications;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.BusinessRuleException;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Cashier sessions, positions and the cash journal (CAISSE_JOUR, CAISSE, OPERATIONS_CAISSES). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CashierSessionService {

    /** A journal is returned in one piece; a longer period must be requested in smaller slices. */
    static final int MAX_JOURNAL_LINES = 5_000;

    private static final Sort SESSION_ORDER = Sort.by(Sort.Order.asc("dteComptable"), Sort.Order.asc("codcais"));
    private static final Sort OPERATION_ORDER = Sort.by(Sort.Order.asc("dteComptable"), Sort.Order.asc("codope"));

    private final CashDeskDayRepository cashDeskDays;
    private final CashDeskRepository cashDesks;
    private final CashOperationRepository cashOperations;

    /** Filtered, paged cashier sessions (branch, cash desk, period; all optional), with the desk name. */
    public PageResponse<CashierSessionDto> searchSessions(CashierSessionFilter filter, Pageable pageable) {
        Map<String, CashDesk> deskCache = new HashMap<>();
        return PageResponse.of(cashDeskDays.findAll(CashDeskDaySpecifications.from(filter), pageable),
                day -> toSession(day, deskCache));
    }

    /** Latest session (position) of one cash desk. */
    public CashierPositionDto getLatestPosition(String branchCode, String cashDeskCode) {
        String branch = Keys.require(branchCode, "branchCode");
        String desk = Keys.require(cashDeskCode, "cashDeskCode");
        return cashDeskDays.findFirstByCodageAndCodcaisOrderByDteComptableDesc(branch, desk)
                .map(CashMapper::toCashierPositionDto)
                .orElseThrow(() -> new ResourceNotFoundException("Cash desk session", branch + "/" + desk));
    }

    /** Positions of every cash desk of a branch for one accounting day. */
    public List<CashierPositionDto> getBranchPositions(String branchCode, LocalDate accountingDate) {
        return cashDeskDays.findByCodageAndDteComptableOrderByCodcaisAsc(
                        Keys.require(branchCode, "branchCode"), Keys.require(accountingDate, "accountingDate").atStartOfDay())
                .stream().map(CashMapper::toCashierPositionDto).toList();
    }

    /** Cash journal of one cash desk over an inclusive period: its sessions and its operations. */
    public CashJournalDto getJournal(String branchCode, String cashDeskCode, LocalDate from, LocalDate to) {
        String branch = Keys.require(branchCode, "branchCode");
        String desk = Keys.require(cashDeskCode, "cashDeskCode");
        Keys.requirePeriod(from, to);

        CashierSessionFilter sessionFilter = CashierSessionFilter.builder()
                .branchCode(branch).cashDeskCode(desk).from(from).to(to).build();
        CashOperationFilter operationFilter = CashOperationFilter.builder()
                .branchCode(branch).cashDeskCode(desk).from(from).to(to).build();
        Specification<CashOperation> operationSpec = CashOperationSpecifications.from(operationFilter);
        long lines = cashOperations.count(operationSpec);
        if (lines > MAX_JOURNAL_LINES) {
            throw new BusinessRuleException("The period holds " + lines + " cash operations; a journal is limited to "
                    + MAX_JOURNAL_LINES + ". Request a shorter period or page through /cash-operations.");
        }

        Map<String, CashDesk> deskCache = new HashMap<>();
        List<CashierSessionDto> sessions = cashDeskDays
                .findAll(CashDeskDaySpecifications.from(sessionFilter), SESSION_ORDER).stream()
                .map(day -> toSession(day, deskCache)).toList();
        List<CashOperationDto> operations = cashOperations.findAll(operationSpec, OPERATION_ORDER).stream()
                .map(CashMapper::toCashOperationDto).toList();

        CashJournalDto journal = CashJournalDto.builder()
                .cashDeskCode(desk).branchCode(branch).build();
        journal.setFrom(from);
        journal.setTo(to);
        journal.setSessions(sessions);
        journal.setOperations(operations);
        return journal;
    }

    private CashierSessionDto toSession(CashDeskDay day, Map<String, CashDesk> deskCache) {
        String key = day.getCodcais() + "/" + day.getCodage();
        CashDesk desk = deskCache.computeIfAbsent(key,
                k -> cashDesks.findById(new CashDeskId(day.getCodcais(), day.getCodage())).orElse(null));
        return CashMapper.toCashierSessionDto(day, desk);
    }
}
