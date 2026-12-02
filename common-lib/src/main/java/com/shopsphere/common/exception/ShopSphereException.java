package com.shopsphere.common.exception;

import lombok.Getter;

@Getter
public abstract class ShopSphereException extends RuntimeException {

    private final String errorCode;

    protected ShopSphereException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }
}
