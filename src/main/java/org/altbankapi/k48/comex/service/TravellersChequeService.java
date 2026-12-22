package org.altbankapi.k48.comex.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.altbankapi.k48.comex.dto.request.TravellersChequeFilter;
import org.altbankapi.k48.comex.dto.response.TravellersChequeDto;
import org.altbankapi.k48.comex.entity.id.TravellersChequeId;
import org.altbankapi.k48.comex.mapper.ComexMapper;
import org.altbankapi.k48.comex.repository.TravellersChequeRepository;
import org.altbankapi.k48.comex.repository.spec.TravellersChequeSpecifications;

import java.util.List;

/** Travellers cheques (TBLTRAVELCHEQUE). Supply, sale and purchase headers have no DTO yet. */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TravellersChequeService {

    private final TravellersChequeRepository cheques;

    /** One travellers cheque by its full key (number, branch, issuer). */
    public TravellersChequeDto getTravellersCheque(String number, String branchCode, String issuerCode) {
        TravellersChequeId id = new TravellersChequeId(Keys.require(number, "number"), Keys.require(branchCode, "branchCode"), Keys.require(issuerCode, "issuerCode"));
        return ComexMapper.toTravellersChequeDto(cheques.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("TravellersCheque", id.getNumtc() + "/" + id.getCodage() + "/" + id.getCodorgtc())));
    }

    /** Travellers cheques carrying this number in a branch (one per issuer). */
    public List<TravellersChequeDto> getByNumber(String number, String branchCode) {
        return cheques.findByNumtcAndCodage(Keys.require(number, "number"), Keys.require(branchCode, "branchCode"))
                .stream().map(ComexMapper::toTravellersChequeDto).toList();
    }

    /** Filtered, paged travellers cheques. */
    public PageResponse<TravellersChequeDto> searchTravellersCheques(TravellersChequeFilter filter, Pageable pageable) {
        return PageResponse.of(cheques.findAll(TravellersChequeSpecifications.from(filter), pageable),
                ComexMapper::toTravellersChequeDto);
    }
}
