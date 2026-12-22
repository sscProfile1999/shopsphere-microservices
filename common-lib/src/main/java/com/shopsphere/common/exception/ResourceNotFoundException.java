package com.shopsphere.common.exception;

import lombok.Getter;

// NOTE: Thrown when something looked up by its id does not exist (e.g. product 42) -> 404 Not Found.
//       The handler builds the errorCode from resourceName, e.g. "Product" -> "PRODUCT_NOT_FOUND".
@Getter
public class ResourceNotFoundException extends RuntimeException {

    private final String resourceName;
    private final Object identifier;

    public ResourceNotFoundException(String resourceName, Object identifier) {
        super(resourceName + " not found: " + identifier);
        this.resourceName = resourceName;
        this.identifier = identifier;
    }
}
