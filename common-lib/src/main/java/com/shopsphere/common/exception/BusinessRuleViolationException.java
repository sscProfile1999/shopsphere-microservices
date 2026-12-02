//Note:Request is valid but breaks a shop rule(e.g. empty cart)->HTTP 400, errorCode says which rule

package com.shopsphere.common.exception;

public class BusinessRuleViolationException extends ShopSphereException {
    protected BusinessRuleViolationException(String errorCode, String message) {
        super(errorCode, message);
    }
}
