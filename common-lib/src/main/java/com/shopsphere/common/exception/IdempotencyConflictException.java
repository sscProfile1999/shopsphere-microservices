package com.shopsphere.common.exception;

// NOTE: Thrown when a request with the same idempotency key is already being processed -> 409 Conflict.
public class IdempotencyConflictException extends RuntimeException {

    public IdempotencyConflictException(String message) {
        super(message);
    }
}
