package org.altbankapi.k48.comex.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.altbankapi.k48.comex.dto.request.SwiftMessageFilter;
import org.altbankapi.k48.comex.dto.response.SwiftMessageDto;
import org.altbankapi.k48.comex.mapper.ComexMapper;
import org.altbankapi.k48.comex.repository.SwiftTransferRepository;
import org.altbankapi.k48.comex.repository.spec.SwiftTransferSpecifications;

import java.math.BigDecimal;
import java.util.List;

/** E-banking SWIFT transfer operations (BQ_EBK_OPE_SWIFT_TRANSFER). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SwiftMessageService {

    private final SwiftTransferRepository swiftTransfers;

    /** One SWIFT operation by its operation id. */
    public SwiftMessageDto getSwiftMessage(BigDecimal operationId) {
        BigDecimal id = Keys.require(operationId, "operationId");
        return ComexMapper.toSwiftMessageDto(swiftTransfers.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("SwiftMessage", id)));
    }

    /** Filtered, paged SWIFT operations (beneficiary IBAN). */
    public PageResponse<SwiftMessageDto> searchSwiftMessages(SwiftMessageFilter filter, Pageable pageable) {
        return PageResponse.of(swiftTransfers.findAll(SwiftTransferSpecifications.from(filter), pageable),
                ComexMapper::toSwiftMessageDto);
    }

    /** Every SWIFT operation paid to one beneficiary IBAN. */
    public List<SwiftMessageDto> getByBeneficiaryIban(String iban) {
        return swiftTransfers.findByBenefIban(Keys.require(iban, "iban")).stream().map(ComexMapper::toSwiftMessageDto).toList();
    }
}
