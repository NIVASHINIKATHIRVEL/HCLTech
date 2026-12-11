package com.fleetmanagement.exception;

public class ValidationException extends FleetManagementException {
    private static final long serialVersionUID = 1L;

    public ValidationException(String message) {
        super(message);
    }
}
