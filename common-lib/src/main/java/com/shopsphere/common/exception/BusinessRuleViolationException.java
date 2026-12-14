package com.shopsphere.common.exception;

public class BusinessRuleViolationException extends ShopSphereException {

    public BusinessRuleViolationException(String errorCode, String message) {
        super(errorCode, message);
    }
}
