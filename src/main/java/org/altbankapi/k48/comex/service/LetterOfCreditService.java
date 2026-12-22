package org.altbankapi.k48.comex.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.altbankapi.k48.comex.dto.request.LetterOfCreditFilter;
import org.altbankapi.k48.comex.dto.response.LcDocumentDto;
import org.altbankapi.k48.comex.dto.response.LetterOfCreditDto;
import org.altbankapi.k48.comex.entity.id.LetterOfCreditId;
import org.altbankapi.k48.comex.mapper.ComexMapper;
import org.altbankapi.k48.comex.repository.LcExpectedDocumentRepository;
import org.altbankapi.k48.comex.repository.LcReceivedDocumentRepository;
import org.altbankapi.k48.comex.repository.LetterOfCreditRepository;
import org.altbankapi.k48.comex.repository.spec.LetterOfCreditSpecifications;

import java.util.List;

/** Documentary credits (TBLCREDOC) and their expected / received documents. */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LetterOfCreditService {

    private final LetterOfCreditRepository letters;
    private final LcExpectedDocumentRepository expectedDocuments;
    private final LcReceivedDocumentRepository receivedDocuments;

    /** One documentary credit with its received documents (key: reference and branch). */
    public LetterOfCreditDto getLetterOfCredit(String reference, String branchCode) {
        LetterOfCreditId id = new LetterOfCreditId(Keys.require(reference, "reference"), Keys.require(branchCode, "branchCode"));
        LetterOfCreditDto dto = ComexMapper.toLetterOfCreditDto(letters.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("LetterOfCredit", id.getRefcdoc() + "/" + id.getCodage())));
        dto.setDocuments(receivedDocuments.findByRefcdocAndCodageOrderByDterecepDesc(id.getRefcdoc(), id.getCodage())
                .stream().map(ComexMapper::toLcDocumentDto).toList());
        return dto;
    }

    /** Filtered, paged list of documentary credits (documents are not loaded in lists). */
    public PageResponse<LetterOfCreditDto> searchLettersOfCredit(LetterOfCreditFilter filter, Pageable pageable) {
        return PageResponse.of(letters.findAll(LetterOfCreditSpecifications.from(filter), pageable),
                ComexMapper::toLetterOfCreditDto);
    }

    /** Documents expected for a credit, in courier order. */
    public List<LcDocumentDto> getExpectedDocuments(String reference, String branchCode) {
        return expectedDocuments.findByRefcdocAndCodageOrderByNumcourAsc(Keys.require(reference, "reference"), Keys.require(branchCode, "branchCode"))
                .stream().map(ComexMapper::toLcDocumentDto).toList();
    }

    /** Documents received for a credit, newest first. */
    public List<LcDocumentDto> getReceivedDocuments(String reference, String branchCode) {
        return receivedDocuments.findByRefcdocAndCodageOrderByDterecepDesc(Keys.require(reference, "reference"), Keys.require(branchCode, "branchCode"))
                .stream().map(ComexMapper::toLcDocumentDto).toList();
    }
}
