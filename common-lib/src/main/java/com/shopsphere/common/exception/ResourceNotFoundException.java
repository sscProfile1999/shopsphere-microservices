package com.shopsphere.common.exception;

import java.util.Locale;
import lombok.Getter;

@Getter
public class ResourceNotFoundException extends ShopSphereException {

    private final String resourceName;
    private final Object identifier;

    public ResourceNotFoundException(String resourceName, Object identifier) {
        super(
            resourceName.toUpperCase(Locale.ROOT) + "_NOT_FOUND",
            resourceName + " not found with id: " + identifier
        );
        this.resourceName = resourceName;
        this.identifier = identifier;
    }
}
