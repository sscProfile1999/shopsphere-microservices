package com.shopsphere.common.exception;

import lombok.Getter;

@Getter
public class IdempotencyConflictException extends ShopSphereException {

    private final String idempotencyKey;

    public IdempotencyConflictException(String idempotencyKey) {
        super(
            "IDEMPOTENCY_CONFLICT",
            "A request with idempotency key " + idempotencyKey + " is already being processed"
        );
        this.idempotencyKey = idempotencyKey;
    }
}
