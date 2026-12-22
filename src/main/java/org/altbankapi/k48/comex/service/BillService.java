package org.altbankapi.k48.comex.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.altbankapi.k48.comex.dto.request.BillFilter;
import org.altbankapi.k48.comex.dto.response.BillDto;
import org.altbankapi.k48.comex.entity.id.BillId;
import org.altbankapi.k48.comex.mapper.ComexMapper;
import org.altbankapi.k48.comex.repository.BillRepository;
import org.altbankapi.k48.comex.repository.FreeBillRepository;
import org.altbankapi.k48.comex.repository.spec.BillSpecifications;
import org.altbankapi.k48.comex.repository.spec.FreeBillSpecifications;

import java.util.List;

/**
 * Bills of exchange from the two tables behind BillDto: free bills (TBLEFFETLIBRE, source FREE_BILL)
 * and domiciled bills (EFFET, source DOMICILED). They are queried separately: the two tables have
 * different keys, so one merged page would not be sortable or countable.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BillService {

    private final FreeBillRepository freeBills;
    private final BillRepository bills;

    /** Free bills sharing one reference (one row per bill number), key: reference and branch. */
    public List<BillDto> getFreeBills(String reference, String branchCode) {
        return freeBills.findByRefeffAndCodage(Keys.require(reference, "reference"), Keys.require(branchCode, "branchCode"))
                .stream().map(ComexMapper::toFreeBillDto).toList();
    }

    /** Filtered, paged free bills. */
    public PageResponse<BillDto> searchFreeBills(BillFilter filter, Pageable pageable) {
        return PageResponse.of(freeBills.findAll(FreeBillSpecifications.from(filter), pageable), ComexMapper::toFreeBillDto);
    }

    /** One domiciled bill (key: domiciliation number and branch). */
    public BillDto getDomiciledBill(String domiciliationNumber, String branchCode) {
        BillId id = new BillId(Keys.require(domiciliationNumber, "domiciliationNumber"), Keys.require(branchCode, "branchCode"));
        return ComexMapper.toDomiciledBillDto(bills.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Bill", id.getNumdomeffet() + "/" + id.getCodage())));
    }

    /** Filtered, paged domiciled bills. */
    public PageResponse<BillDto> searchDomiciledBills(BillFilter filter, Pageable pageable) {
        return PageResponse.of(bills.findAll(BillSpecifications.from(filter), pageable), ComexMapper::toDomiciledBillDto);
    }

    /** Domiciled bills drawn on one account (NUMCPTE_TIRE), newest first. */
    public List<BillDto> getBillsDrawnOnAccount(String accountNumber) {
        return bills.findByNumcpteTireOrderByDtesaisieDesc(Keys.require(accountNumber, "accountNumber"))
                .stream().map(ComexMapper::toDomiciledBillDto).toList();
    }
}
