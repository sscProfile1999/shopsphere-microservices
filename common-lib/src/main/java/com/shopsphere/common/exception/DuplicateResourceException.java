package com.shopsphere.common.exception;

//Note:Thrown when creating something that already exists (e.g. same email, same SKU)
//Returns HTTP 409 conflict. The caller picks up the errorCode "Duplicate Email"
public class DuplicateResourceException extends ShopSphereException {

    public DuplicateResourceException(String errorCode, String message) {
        super(errorCode, message);
    }
}
