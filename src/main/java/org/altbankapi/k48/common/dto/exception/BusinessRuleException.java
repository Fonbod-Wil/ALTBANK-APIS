package org.altbankapi.k48.common.dto.exception;

/** A banking rule forbids the operation, for example an inactive account (maps to HTTP 422). */
public class BusinessRuleException extends ApiException {

    public BusinessRuleException(String message) {
        super("BUSINESS_RULE", message);
    }
}
