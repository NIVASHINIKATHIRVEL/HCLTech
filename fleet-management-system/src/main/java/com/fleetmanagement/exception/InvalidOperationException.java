package com.fleetmanagement.exception;

public class InvalidOperationException extends FleetManagementException {
    private static final long serialVersionUID = 1L;

    public InvalidOperationException(String message) {
        super(message);
    }
}
