package org.altbankapi.k48.transfer.service;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Values the VIREMENT insert needs that are NOT known from the schema and must be confirmed against
 * existing rows before go-live. They are configuration, not code, so nothing is guessed:
 * <pre>
 * altbank.transfer.initial-status=...   # VIREMENT.ETATVIR of a freshly created transfer
 * altbank.transfer.operation-code=...   # VIREMENT.CODOPE
 * </pre>
 * While either is blank, createExternalTransfer refuses to run.
 */
@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "altbank.transfer")
public class TransferProperties {

    private String initialStatus;

    private String operationCode;
}
