package com.shopsphere.common.exception;

// NOTE: One wrong input field and why it's wrong, e.g. ("email", "must be a well-formed email address").
//       Added to the error response as "fieldErrors", for validation errors only.
public record FieldViolation(String field, String message) {
}
