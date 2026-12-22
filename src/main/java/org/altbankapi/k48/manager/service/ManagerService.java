package org.altbankapi.k48.manager.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.manager.dto.request.ManagerFilter;
import org.altbankapi.k48.manager.dto.response.ManagerDto;
import org.altbankapi.k48.manager.mapper.ManagerMapper;
import org.altbankapi.k48.manager.repository.AccountManagerRepository;
import org.altbankapi.k48.manager.repository.spec.AccountManagerSpecifications;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Account managers (GESTIONNAIRE). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ManagerService {

    private final AccountManagerRepository managers;

    /** One account manager by code. */
    public ManagerDto getManager(String managerCode) {
        String code = Keys.require(managerCode, "managerCode");
        return managers.findById(code).map(ManagerMapper::toManagerDto)
                .orElseThrow(() -> new ResourceNotFoundException("Account manager", code));
    }

    /** Filtered, paged manager list (branch, name; all optional). */
    public PageResponse<ManagerDto> searchManagers(ManagerFilter filter, Pageable pageable) {
        return PageResponse.of(managers.findAll(AccountManagerSpecifications.from(filter), pageable), ManagerMapper::toManagerDto);
    }

    /** Managers of one branch, ordered by name. */
    public List<ManagerDto> getBranchManagers(String branchCode) {
        return managers.findByCodageOrderByNomAsc(Keys.require(branchCode, "branchCode"))
                .stream().map(ManagerMapper::toManagerDto).toList();
    }
}
