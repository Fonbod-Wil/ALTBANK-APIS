package org.altbankapi.k48.customer.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.customer.dto.response.RelatedPartyDto;
import org.altbankapi.k48.customer.mapper.CustomerMapper;
import org.altbankapi.k48.customer.repository.BeneficiaryRepository;
import org.altbankapi.k48.customer.repository.DirectorRepository;
import org.altbankapi.k48.customer.repository.GuardianRepository;
import org.altbankapi.k48.customer.repository.ShareholderRepository;
import org.altbankapi.k48.customer.repository.SpouseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/** Parties related to a customer: spouses, beneficiaries, guardians, directors and shareholders. */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RelatedPartyService {

    private final SpouseRepository spouses;
    private final BeneficiaryRepository beneficiaries;
    private final GuardianRepository guardians;
    private final DirectorRepository directors;
    private final ShareholderRepository shareholders;

    /** All related parties of a customer, grouped by relation type (SPOUSE, BENEFICIARY, GUARDIAN, DIRECTOR, SHAREHOLDER). */
    public List<RelatedPartyDto> getRelatedParties(String customerCode) {
        String code = Keys.require(customerCode, "customerCode");
        List<RelatedPartyDto> all = new ArrayList<>();
        spouses.findByCodclient(code).forEach(r -> all.add(CustomerMapper.toRelatedPartyDto(r)));
        beneficiaries.findByCodclient(code).forEach(r -> all.add(CustomerMapper.toRelatedPartyDto(r)));
        guardians.findByCodclient(code).forEach(r -> all.add(CustomerMapper.toRelatedPartyDto(r)));
        directors.findByCodclient(code).forEach(r -> all.add(CustomerMapper.toRelatedPartyDto(r)));
        shareholders.findByCodclient(code).forEach(r -> all.add(CustomerMapper.toRelatedPartyDto(r)));
        return all;
    }

    /** Shareholders of a legal-entity customer. */
    public List<RelatedPartyDto> getShareholders(String customerCode) {
        String code = Keys.require(customerCode, "customerCode");
        return shareholders.findByCodclient(code).stream().map(CustomerMapper::toRelatedPartyDto).toList();
    }

    /** Directors of a legal-entity customer. */
    public List<RelatedPartyDto> getDirectors(String customerCode) {
        String code = Keys.require(customerCode, "customerCode");
        return directors.findByCodclient(code).stream().map(CustomerMapper::toRelatedPartyDto).toList();
    }
}
