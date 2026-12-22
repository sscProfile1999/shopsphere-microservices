package com.shopsphere.common.exception;

import lombok.Getter;

// NOTE: Thrown when creating something that already exists (e.g. same email) -> 409 Conflict.
//       The code that throws it chooses the errorCode, e.g. "DUPLICATE_EMAIL".
@Getter
public class DuplicateResourceException extends RuntimeException {

    private final String errorCode;

    public DuplicateResourceException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }
}
