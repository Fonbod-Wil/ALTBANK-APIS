package org.altbankapi.k48.comex.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.altbankapi.k48.comex.dto.request.DocumentaryCollectionFilter;
import org.altbankapi.k48.comex.dto.response.DocumentaryCollectionDto;
import org.altbankapi.k48.comex.entity.id.DocumentaryCollectionId;
import org.altbankapi.k48.comex.mapper.ComexMapper;
import org.altbankapi.k48.comex.repository.DocumentaryCollectionRepository;
import org.altbankapi.k48.comex.repository.spec.DocumentaryCollectionSpecifications;

/** Documentary collections (TBLREMDOC). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DocumentaryCollectionService {

    private final DocumentaryCollectionRepository collections;

    /** One documentary collection (key: reference and branch). */
    public DocumentaryCollectionDto getCollection(String reference, String branchCode) {
        DocumentaryCollectionId id = new DocumentaryCollectionId(Keys.require(reference, "reference"), Keys.require(branchCode, "branchCode"));
        return ComexMapper.toDocumentaryCollectionDto(collections.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("DocumentaryCollection", id.getRefrdoc() + "/" + id.getCodage())));
    }

    /** Filtered, paged list of documentary collections. */
    public PageResponse<DocumentaryCollectionDto> searchCollections(DocumentaryCollectionFilter filter, Pageable pageable) {
        return PageResponse.of(collections.findAll(DocumentaryCollectionSpecifications.from(filter), pageable),
                ComexMapper::toDocumentaryCollectionDto);
    }
}
