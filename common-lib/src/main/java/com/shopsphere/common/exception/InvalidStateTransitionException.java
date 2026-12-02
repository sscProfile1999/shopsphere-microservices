package com.shopsphere.common.exception;

import lombok.Getter;

@Getter
public class InvalidStateTransitionException extends ShopSphereException {

    private final Object currentState;
    private final Object event;

    public InvalidStateTransitionException(Object currentState, Object event) {
        super(
            "INVALID_STATE_TRANSITION",
            "Cannot apply event " + event + " in state " + currentState
        );
        this.currentState = currentState;
        this.event = event;
    }
}
