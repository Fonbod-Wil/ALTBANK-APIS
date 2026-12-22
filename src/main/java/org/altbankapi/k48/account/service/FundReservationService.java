package org.altbankapi.k48.account.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.account.dto.response.FundReservationDto;
import org.altbankapi.k48.account.entity.Account;
import org.altbankapi.k48.account.entity.FundReservation;
import org.altbankapi.k48.account.mapper.AccountMapper;
import org.altbankapi.k48.account.repository.FundReservationRepository;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Fund reservations (RESERVATION_FOND): amounts blocked on an account. */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FundReservationService {

    private final AccountService accountService;
    private final FundReservationRepository reservations;

    /**
     * Reservations of one account, newest first. {@code status} (ETAT_RESERVATION) is optional:
     * null or blank returns every state.
     */
    public List<FundReservationDto> getAccountReservations(String accountNumber, String currencyCode,
                                                           String branchCode, String status) {
        Account account = accountService.requireAccount(accountNumber, currencyCode, branchCode);
        List<FundReservation> rows = (status == null || status.isBlank())
                ? reservations.findByNumcpteAndCoddevAndCodageOrderByDateReservationDesc(
                        account.getNumcpte(), account.getCoddev(), account.getCodage())
                : reservations.findByNumcpteAndCoddevAndCodageAndEtatReservationOrderByDateReservationDesc(
                        account.getNumcpte(), account.getCoddev(), account.getCodage(), status.trim());
        return rows.stream().map(AccountMapper::toFundReservationDto).toList();
    }

    /** Reservations of one customer across all accounts, newest first, paged. */
    public PageResponse<FundReservationDto> getCustomerReservations(String customerCode, Pageable pageable) {
        String code = Keys.require(customerCode, "customerCode");
        return PageResponse.of(reservations.findByCodclientOrderByDateReservationDesc(code, pageable),
                AccountMapper::toFundReservationDto);
    }
}
