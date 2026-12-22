package com.shopsphere.common.exception;

import lombok.Getter;

// NOTE: Thrown when a caller sends too many requests -> 429 Too Many Requests.
//       retryAfterSeconds tells the client how long to wait before trying again.
@Getter
public class RateLimitException extends RuntimeException {

    private final int retryAfterSeconds;
    private final int remaining;

    public RateLimitException(String message, int retryAfterSeconds) {
        super(message);
        this.retryAfterSeconds = retryAfterSeconds;
        this.remaining = 0;
    }
}
