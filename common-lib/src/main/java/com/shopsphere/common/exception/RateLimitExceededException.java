package com.shopsphere.common.exception;

import lombok.Getter;

@Getter
public class RateLimitExceededException extends ShopSphereException {

    private final long limit;
    private final long retryAfterSeconds;
    private final long resetEpochSeconds;

    public RateLimitExceededException(long limit, long retryAfterSeconds, long resetEpochSeconds) {
        super(
            "RATE_LIMIT_EXCEEDED",
            "Rate limit of " + limit + " requests exceeded. Retry after " + retryAfterSeconds + " seconds"
        );
        this.limit = limit;
        this.retryAfterSeconds = retryAfterSeconds;
        this.resetEpochSeconds = resetEpochSeconds;
    }
}
