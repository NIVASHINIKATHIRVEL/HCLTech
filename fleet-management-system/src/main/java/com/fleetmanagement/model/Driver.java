package com.fleetmanagement.model;

import java.time.LocalDate;

import com.fleetmanagement.exception.InvalidOperationException;
import com.fleetmanagement.exception.ValidationException;

public class Driver extends BaseEntity {
    private String drivingLicenceNumber;
    private String name;
    private String phoneNumber;
    private LocalDate licenceExpiryDate;
    private DriverStatus status;

    public Driver(String name, String phoneNumber, String drivingLicenceNumber, LocalDate licenceExpiryDate) {
        this.name = requireText(name, "Driver name");
        this.phoneNumber = requireText(phoneNumber, "Phone number");
        this.drivingLicenceNumber = requireText(drivingLicenceNumber, "Driving licence number");
        this.licenceExpiryDate = requireDate(licenceExpiryDate, "Licence expiry date");
        this.status = DriverStatus.AVAILABLE;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getDrivingLicenceNumber() {
        return drivingLicenceNumber;
    }

    public LocalDate getLicenceExpiryDate() {
        return licenceExpiryDate;
    }

    public DriverStatus getStatus() {
        return status;
    }

    public void updateDetails(String name, String phoneNumber) {
        this.name = requireText(name, "Driver name");
        this.phoneNumber = requireText(phoneNumber, "Phone number");
    }

    public void renewLicence(String newLicenceNumber, LocalDate newExpiryDate) {
        String validatedLicenceNumber = requireText(newLicenceNumber, "Driving licence number");
        LocalDate validatedExpiryDate = requireDate(newExpiryDate, "Licence expiry date");
        drivingLicenceNumber = validatedLicenceNumber;
        licenceExpiryDate = validatedExpiryDate;
    }

    public boolean isLicenceExpired(LocalDate onDate) {
        requireDate(onDate, "Comparison date");
        return licenceExpiryDate.isBefore(onDate);
    }

    public void markOnTrip() {
        requireStatus(DriverStatus.AVAILABLE, "Only an available driver can be assigned to a trip.");
        if (isLicenceExpired(LocalDate.now())) {
            throw new InvalidOperationException("A driver with an expired licence cannot start a trip.");
        }
        status = DriverStatus.ON_TRIP;
    }

    public void markAvailable() {
        requireStatus(DriverStatus.ON_TRIP, "Only a driver on a trip can be returned to available status.");
        status = DriverStatus.AVAILABLE;
    }

    public void deactivate() {
        if (status == DriverStatus.ON_TRIP) {
            throw new InvalidOperationException("A driver on a trip cannot be deactivated.");
        }
        status = DriverStatus.INACTIVE;
    }

    private void requireStatus(DriverStatus expected, String message) {
        if (status != expected) {
            throw new InvalidOperationException(message);
        }
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new ValidationException(fieldName + " cannot be blank.");
        }
        return value.trim();
    }

    private static LocalDate requireDate(LocalDate value, String fieldName) {
        if (value == null) {
            throw new ValidationException(fieldName + " cannot be null.");
        }
        return value;
    }
}
