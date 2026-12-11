package com.fleetmanagement.exception;

public class FleetManagementException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public FleetManagementException(String message) {
        super(message);
    }
}
