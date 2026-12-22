package com.shopsphere.common.exception;

import lombok.Getter;

// NOTE: Thrown by a state machine when an event is not allowed in the current status
//       (e.g. CAPTURE_REQUEST on a FAILED payment) -> 409 Conflict.
@Getter
public class InvalidStateTransitionException extends RuntimeException {

    private final String currentStatus;
    private final String attemptedEvent;

    public InvalidStateTransitionException(String currentStatus, String attemptedEvent) {
        super("Invalid transition from " + currentStatus + " with event " + attemptedEvent);
        this.currentStatus = currentStatus;
        this.attemptedEvent = attemptedEvent;
    }
}
