package org.altbankapi.k48.reference.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.reference.dto.response.BranchDto;
import org.altbankapi.k48.reference.dto.response.CountryDto;
import org.altbankapi.k48.reference.dto.response.CurrencyDto;
import org.altbankapi.k48.reference.dto.response.OperationTypeDto;
import org.altbankapi.k48.reference.dto.response.TownDto;
import org.altbankapi.k48.reference.mapper.ReferenceMapper;
import org.altbankapi.k48.reference.repository.BranchRepository;
import org.altbankapi.k48.reference.repository.CountryRepository;
import org.altbankapi.k48.reference.repository.CurrencyRepository;
import org.altbankapi.k48.reference.repository.OperationTypeRepository;
import org.altbankapi.k48.reference.repository.TownRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Small reference tables: branches, currencies, countries, towns, operation types. All lists are bounded and ordered. */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReferenceDataService {

    private final BranchRepository branches;
    private final CurrencyRepository currencies;
    private final CountryRepository countries;
    private final TownRepository towns;
    private final OperationTypeRepository operationTypes;

    /** Every branch, by code. */
    public List<BranchDto> getBranches() {
        return branches.findAllByOrderByCodageAsc().stream().map(ReferenceMapper::toBranchDto).toList();
    }

    /** Branches in one state (AGENCE.ETATAGE); the code values are the bank's own. */
    public List<BranchDto> getBranchesByStatus(String status) {
        return branches.findByEtatageOrderByCodageAsc(Keys.require(status, "status")).stream().map(ReferenceMapper::toBranchDto).toList();
    }

    /** Branches of one bank (AGENCE.CODBNK). */
    public List<BranchDto> getBranchesOfBank(String bankCode) {
        return branches.findByCodbnkOrderByCodageAsc(Keys.require(bankCode, "bankCode")).stream().map(ReferenceMapper::toBranchDto).toList();
    }

    /** One branch by code. */
    public BranchDto getBranch(String branchCode) {
        String code = Keys.require(branchCode, "branchCode");
        return branches.findById(code).map(ReferenceMapper::toBranchDto)
                .orElseThrow(() -> new ResourceNotFoundException("Branch", code));
    }

    /** Every currency, by code. */
    public List<CurrencyDto> getCurrencies() {
        return currencies.findAllByOrderByCoddevAsc().stream().map(ReferenceMapper::toCurrencyDto).toList();
    }

    /** One currency by internal code (DEVISE.CODDEV). */
    public CurrencyDto getCurrency(String currencyCode) {
        String code = Keys.require(currencyCode, "currencyCode");
        return currencies.findById(code).map(ReferenceMapper::toCurrencyDto)
                .orElseThrow(() -> new ResourceNotFoundException("Currency", code));
    }

    /** One currency by ISO code (for example USD). */
    public CurrencyDto getCurrencyByIso(String isoCode) {
        String iso = Keys.require(isoCode, "isoCode");
        return currencies.findFirstByCodisodev(iso).map(ReferenceMapper::toCurrencyDto)
                .orElseThrow(() -> new ResourceNotFoundException("Currency (ISO)", iso));
    }

    /** Every country, by name. */
    public List<CountryDto> getCountries() {
        return countries.findAllByOrderByNompaysAsc().stream().map(ReferenceMapper::toCountryDto).toList();
    }

    /** One country by code. */
    public CountryDto getCountry(String countryCode) {
        String code = Keys.require(countryCode, "countryCode");
        return countries.findById(code).map(ReferenceMapper::toCountryDto)
                .orElseThrow(() -> new ResourceNotFoundException("Country", code));
    }

    /** Every town, by name. */
    public List<TownDto> getTowns() {
        return towns.findAllByOrderByNomvilAsc().stream().map(ReferenceMapper::toTownDto).toList();
    }

    /** Towns of one country, by name. */
    public List<TownDto> getTownsOfCountry(String countryCode) {
        return towns.findByCodpaysOrderByNomvilAsc(Keys.require(countryCode, "countryCode")).stream().map(ReferenceMapper::toTownDto).toList();
    }

    /** Every operation type, by code. */
    public List<OperationTypeDto> getOperationTypes() {
        return operationTypes.findAllByOrderByCodtypeopeAsc().stream().map(ReferenceMapper::toOperationTypeDto).toList();
    }

    /** One operation type by code. */
    public OperationTypeDto getOperationType(String operationTypeCode) {
        String code = Keys.require(operationTypeCode, "operationTypeCode");
        return operationTypes.findById(code).map(ReferenceMapper::toOperationTypeDto)
                .orElseThrow(() -> new ResourceNotFoundException("OperationType", code));
    }
}
