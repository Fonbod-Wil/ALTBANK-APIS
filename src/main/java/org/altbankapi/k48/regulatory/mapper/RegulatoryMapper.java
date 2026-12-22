package org.altbankapi.k48.regulatory.mapper;

import org.altbankapi.k48.regulatory.dto.response.ReportingPeriodDto;
import org.altbankapi.k48.regulatory.entity.ReportingPeriod;

/**
 * Entity / view row to DTO mapping for the regulatory module.
 *
 * <p>Static, null-safe and free of any logic: every field is a straight copy of the column the
 * DTO field documents (see the {@code TABLE.COLUMN} comment on each DTO field). Fields that are
 * computed or assembled from other tables are NOT set here; the service fills them in.
 */
public final class RegulatoryMapper {

    private RegulatoryMapper() {
    }

    /** ReportingPeriod to ReportingPeriodDto. */
    public static ReportingPeriodDto toReportingPeriodDto(ReportingPeriod e) {
        if (e == null) {
            return null;
        }
        return ReportingPeriodDto.builder()
                .reference(e.getRefperiode())
                .startDate(e.getDtedebut())
                .endDate(e.getDtefin())
                .label(e.getIntperiode())
                .periodicity(e.getPeriodicite())
                .month(e.getNummois())
                .valid(e.getValide())
                .fiscalYear(e.getExercice())
                .current(e.getPeriodeCourante())
                .build();
    }
}
