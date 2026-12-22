package com.shopsphere.common.exception;

import lombok.Getter;

// NOTE: The request is valid, but a business rule says no (e.g. "OUT_OF_STOCK") -> 400 Bad Request.
//       The code that throws it chooses the errorCode and the message.
@Getter
public class BusinessRuleViolationException extends RuntimeException {

    private final String errorCode;

    public BusinessRuleViolationException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }
}
