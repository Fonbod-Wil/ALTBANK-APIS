package org.altbankapi.k48.regulatory.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.regulatory.dto.response.ReportingPeriodDto;
import org.altbankapi.k48.regulatory.mapper.RegulatoryMapper;
import org.altbankapi.k48.regulatory.repository.ReportingPeriodRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Regulatory reporting periods (ALTCERBER.TBL_PERIODE).
 *
 * <p>Not implemented yet: SaveBalanceHistoryCommand, SaveCurrencyRateCommand and the balance
 * generation job. Their PL/SQL signatures are still pending, so no service method is invented.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReportingPeriodService {

    private final ReportingPeriodRepository periods;

    /** One period by reference. */
    public ReportingPeriodDto getPeriod(String reference) {
        String ref = Keys.require(reference, "reference");
        return periods.findById(ref).map(RegulatoryMapper::toReportingPeriodDto)
                .orElseThrow(() -> new ResourceNotFoundException("ReportingPeriod", ref));
    }

    /** Periods of a fiscal year, oldest first. */
    public List<ReportingPeriodDto> getPeriodsOfYear(BigDecimal fiscalYear) {
        return periods.findByExerciceOrderByDtedebutAsc(Keys.require(fiscalYear, "fiscalYear"))
                .stream().map(RegulatoryMapper::toReportingPeriodDto).toList();
    }

    /** The current period (PERIODE_COURANTE = 1), when one is flagged. */
    public ReportingPeriodDto getCurrentPeriod() {
        return periods.findFirstByPeriodeCouranteOrderByDtedebutDesc(BigDecimal.ONE)
                .map(RegulatoryMapper::toReportingPeriodDto)
                .orElseThrow(() -> new ResourceNotFoundException("No current reporting period is flagged"));
    }

    /** Periods by validity flag (TBL_PERIODE.VALIDE), newest first. */
    public List<ReportingPeriodDto> getPeriodsByValidity(String validFlag) {
        return periods.findByValideOrderByDtedebutDesc(Keys.require(validFlag, "validFlag"))
                .stream().map(RegulatoryMapper::toReportingPeriodDto).toList();
    }
}
