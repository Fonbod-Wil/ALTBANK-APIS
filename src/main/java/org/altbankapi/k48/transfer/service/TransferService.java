package org.altbankapi.k48.transfer.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.account.entity.Account;
import org.altbankapi.k48.account.service.AccountService;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.BusinessRuleException;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.transfer.dto.request.CreateExternalTransferCommand;
import org.altbankapi.k48.transfer.dto.request.TransferFilter;
import org.altbankapi.k48.transfer.dto.response.TransferDto;
import org.altbankapi.k48.transfer.dto.response.TransferResultDto;
import org.altbankapi.k48.transfer.dto.response.TransferSummaryDto;
import org.altbankapi.k48.transfer.entity.Transfer;
import org.altbankapi.k48.transfer.entity.id.TransferId;
import org.altbankapi.k48.transfer.mapper.TransferMapper;
import org.altbankapi.k48.transfer.repository.TransferRepository;
import org.altbankapi.k48.transfer.repository.spec.TransferSpecifications;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

/** Transfers (VIREMENT): read use cases and the creation of an external transfer. */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TransferService {

    private final TransferRepository transfers;
    private final AccountService accountService;
    private final TransferReferenceGenerator references;
    private final TransferProperties properties;

    /** One transfer by (reference, branch). */
    public TransferDto getTransfer(String reference, String branchCode) {
        TransferId id = new TransferId(Keys.require(reference, "reference"), Keys.require(branchCode, "branchCode"));
        return transfers.findById(id).map(TransferMapper::toTransferDto)
                .orElseThrow(() -> new ResourceNotFoundException("Transfer", reference + "/" + branchCode));
    }

    /** Filtered, paged transfer list. */
    public PageResponse<TransferSummaryDto> searchTransfers(TransferFilter filter, Pageable pageable) {
        return PageResponse.of(transfers.findAll(TransferSpecifications.from(filter), pageable),
                TransferMapper::toTransferSummaryDto);
    }

    /** Transfers debited from one account (CPTEADEBITER), paged. */
    public PageResponse<TransferSummaryDto> getTransfersDebitedFrom(String debitAccount, Pageable pageable) {
        String account = Keys.require(debitAccount, "debitAccount");
        return PageResponse.of(transfers.findByCpteadebiter(account, pageable), TransferMapper::toTransferSummaryDto);
    }

    /**
     * Creates an external transfer: validates the debit account, takes the next reference from
     * SEQ_VIREMENT and inserts the VIREMENT row. It does NOT post any balance movement (open point
     * G-01), which {@code balancePosted=false} in the result states explicitly.
     *
     * <p>{@code idempotencyKey} is required but not yet enforced: there is no table to remember it
     * in, so a retried request creates a second transfer until that store exists.
     *
     * @param userCode the authenticated bank user, stored in VIREMENT.CODUTI
     */
    @Transactional
    public TransferResultDto createExternalTransfer(CreateExternalTransferCommand command,
                                                    String idempotencyKey, String userCode) {
        Keys.require(command, "command");
        Keys.require(idempotencyKey, "Idempotency-Key");
        String user = Keys.require(userCode, "userCode");
        requireConfigured(properties.getInitialStatus(), "altbank.transfer.initial-status");
        requireConfigured(properties.getOperationCode(), "altbank.transfer.operation-code");

        Account debit = accountService.requireAccount(command.getDebitAccount(), command.getDebitCurrencyCode(), command.getBranchCode());
        if (debit.getCodmut() == null || !debit.getCodmut().equals(command.getOriginatorCustomerCode())) {
            throw new BusinessRuleException("Debit account " + command.getDebitAccount()
                    + " does not belong to customer " + command.getOriginatorCustomerCode());
        }

        LocalDateTime now = LocalDateTime.now();
        Transfer transfer = Transfer.builder()
                .refvir(references.next(command.getBranchCode()))
                .codage(command.getBranchCode())
                .codtypeope(command.getOperationTypeCode())
                .montvir(command.getAmount())
                .coddev(command.getCurrencyCode())
                .cpteadebiter(command.getDebitAccount())
                .coddevCptedb(command.getDebitCurrencyCode())
                .codclientod(command.getOriginatorCustomerCode())
                .donneurOrdre(command.getOriginator())
                .adresseOrd(command.getOriginatorAddress())
                .beneficiaire(command.getBeneficiary())
                .compteBenef(command.getBeneficiaryAccount())
                .adrbenefvir(command.getBeneficiaryAddress())
                .codbnk(command.getBankCode())
                .codguichet(command.getCounterCode())
                .domiciliation(command.getDomiciliation())
                .motif(command.getReason())
                .etatvir(properties.getInitialStatus())
                .codope(properties.getOperationCode())
                .dtecomp(LocalDate.now().atStartOfDay())
                .coduti(user)
                .dtemod(now)
                .build();
        Transfer saved = transfers.save(transfer);

        TransferResultDto result = TransferMapper.toTransferResultDto(saved);
        result.setBalancePosted(false);
        result.setMessage("Transfer recorded; the balance has not been posted (open point G-01).");
        return result;
    }

    private static void requireConfigured(String value, String property) {
        if (value == null || value.isBlank()) {
            throw new BusinessRuleException("External transfers are not enabled: property '" + property + "' is not configured");
        }
    }
}
