package org.altbankapi.k48.guarantee.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.guarantee.dto.response.GuaranteeTypeDto;
import org.altbankapi.k48.guarantee.entity.GuaranteeNature;
import org.altbankapi.k48.guarantee.mapper.GuaranteeMapper;
import org.altbankapi.k48.guarantee.repository.GuaranteeNatureRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Guarantee reference data: natures (NATURE_GARANTI), the one parameter table that has a DTO. */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GuaranteeReferenceService {

    private final GuaranteeNatureRepository natures;

    /** All guarantee natures ordered by code (small parameter table). */
    public List<GuaranteeTypeDto> getGuaranteeNatures() {
        return natures.findAllByOrderByCodnatgarAsc().stream().map(GuaranteeMapper::toGuaranteeTypeDto).toList();
    }

    /** One guarantee nature by code. */
    public GuaranteeTypeDto getGuaranteeNature(String natureCode) {
        String code = Keys.require(natureCode, "natureCode");
        GuaranteeNature nature = natures.findById(code).orElseThrow(() ->
                new ResourceNotFoundException("Guarantee nature", code));
        return GuaranteeMapper.toGuaranteeTypeDto(nature);
    }
}
