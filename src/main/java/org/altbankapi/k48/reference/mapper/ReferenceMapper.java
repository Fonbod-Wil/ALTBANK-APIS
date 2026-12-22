package org.altbankapi.k48.reference.mapper;

import org.altbankapi.k48.reference.dto.response.BranchDto;
import org.altbankapi.k48.reference.dto.response.CountryDto;
import org.altbankapi.k48.reference.dto.response.CurrencyDto;
import org.altbankapi.k48.reference.dto.response.OperationTypeDto;
import org.altbankapi.k48.reference.dto.response.TownDto;
import org.altbankapi.k48.reference.entity.Branch;
import org.altbankapi.k48.reference.entity.Country;
import org.altbankapi.k48.reference.entity.Currency;
import org.altbankapi.k48.reference.entity.OperationType;
import org.altbankapi.k48.reference.entity.Town;

/**
 * Entity / view row to DTO mapping for the reference module.
 *
 * <p>Static, null-safe and free of any logic: every field is a straight copy of the column the
 * DTO field documents (see the {@code TABLE.COLUMN} comment on each DTO field). Fields that are
 * computed or assembled from other tables are NOT set here; the service fills them in.
 */
public final class ReferenceMapper {

    private ReferenceMapper() {
    }

    /** Branch to BranchDto. */
    public static BranchDto toBranchDto(Branch e) {
        if (e == null) {
            return null;
        }
        return BranchDto.builder()
                .code(e.getCodage())
                .name(e.getNomage())
                .address(e.getAdrage())
                .phone(e.getTelage())
                .email(e.getMailage())
                .location(e.getLocage())
                .bankCode(e.getCodbnk())
                .counterCode(e.getCodguichet())
                .status(e.getEtatage())
                .branchType(e.getTypeage())
                .accountingDate(e.getDtecompage())
                .build();
    }

    /** Country to CountryDto. */
    public static CountryDto toCountryDto(Country e) {
        if (e == null) {
            return null;
        }
        return CountryDto.builder()
                .code(e.getCodpays())
                .isoCode(e.getCodisopays())
                .shortLabel(e.getLibcourt())
                .name(e.getNompays())
                .nationality(e.getNomNationalite())
                .build();
    }

    /** Currency to CurrencyDto. */
    public static CurrencyDto toCurrencyDto(Currency e) {
        if (e == null) {
            return null;
        }
        return CurrencyDto.builder()
                .code(e.getCoddev())
                .isoCode(e.getCodisodev())
                .label(e.getLibdev())
                .shortLabel(e.getLibcourtdev())
                .decimals(e.getNbredecimalmont())
                .rateToLocal(e.getTauxSurDevNat())
                .clearable(e.getCompensable())
                .build();
    }

    /** OperationType to OperationTypeDto. */
    public static OperationTypeDto toOperationTypeDto(OperationType e) {
        if (e == null) {
            return null;
        }
        return OperationTypeDto.builder()
                .code(e.getCodtypeope())
                .label(e.getLibtypeope())
                .journalCode(e.getCodjn())
                .nature(e.getNatureTypeope())
                .build();
    }

    /** Town to TownDto. */
    public static TownDto toTownDto(Town e) {
        if (e == null) {
            return null;
        }
        return TownDto.builder()
                .code(e.getCodvil())
                .name(e.getNomvil())
                .countryCode(e.getCodpays())
                .build();
    }
}
