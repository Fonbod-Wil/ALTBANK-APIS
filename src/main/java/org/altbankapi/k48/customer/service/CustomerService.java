package org.altbankapi.k48.customer.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.customer.dto.request.CustomerFilter;
import org.altbankapi.k48.customer.dto.response.CustomerDto;
import org.altbankapi.k48.customer.dto.response.CustomerSummaryDto;
import org.altbankapi.k48.customer.mapper.CustomerMapper;
import org.altbankapi.k48.customer.repository.ClientViewRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Customer master (VUE_CLIENT: MUTUALISTES joined with person / legal entity). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CustomerService {

    private final ClientViewRepository clients;

    /** One customer by customer code. */
    public CustomerDto getCustomer(String customerCode) {
        String code = Keys.require(customerCode, "customerCode");
        return clients.findByCodmut(code).map(CustomerMapper::toCustomerDto)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", code));
    }

    /** Filtered, paged customer list (name, type, status, branch, manager, phone; all optional). */
    public PageResponse<CustomerSummaryDto> searchCustomers(CustomerFilter filter, Pageable pageable) {
        return PageResponse.of(clients.search(filter, pageable), CustomerMapper::toCustomerSummaryDto);
    }

    /** True when the customer code exists. */
    public boolean customerExists(String customerCode) {
        return clients.findByCodmut(Keys.require(customerCode, "customerCode")).isPresent();
    }
}
