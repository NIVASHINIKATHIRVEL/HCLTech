package com.fleetmanagement.model;

import com.fleetmanagement.exception.InvalidOperationException;
import com.fleetmanagement.exception.ValidationException;

public class Vehicle extends BaseEntity implements Comparable<Vehicle> {
    private final String registrationNumber;
    private String model;
    private String type;
    private int odometerKilometres;
    private VehicleStatus status;

    public Vehicle(String registrationNumber, String model, String type, int odometerKilometres) {
        this.registrationNumber = requireText(registrationNumber, "Registration number");
        this.model = requireText(model, "Model");
        this.type = requireText(type, "Vehicle type");
        validateOdometer(odometerKilometres);
        this.odometerKilometres = odometerKilometres;
        this.status = VehicleStatus.AVAILABLE;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getModel() {
        return model;
    }

    public String getType() {
        return type;
    }

    public int getOdometerKilometres() {
        return odometerKilometres;
    }

    public VehicleStatus getStatus() {
        return status;
    }

    public void updateDetails(String model, String type) {
        this.model = requireText(model, "Model");
        this.type = requireText(type, "Vehicle type");
    }

    public void recordOdometer(int newReadingKilometres) {
        validateOdometer(newReadingKilometres);
        if (newReadingKilometres < odometerKilometres) {
            throw new InvalidOperationException("Vehicle odometer cannot decrease.");
        }
        odometerKilometres = newReadingKilometres;
    }

    public void markOnTrip() {
        requireStatus(VehicleStatus.AVAILABLE, "Only an available vehicle can be assigned to a trip.");
        status = VehicleStatus.ON_TRIP;
    }

    public void markAvailable() {
        requireStatus(VehicleStatus.ON_TRIP, "Only a vehicle on a trip can be returned to available status.");
        status = VehicleStatus.AVAILABLE;
    }

    public void markForMaintenance() {
        if (status == VehicleStatus.ON_TRIP) {
            throw new InvalidOperationException("A vehicle on a trip cannot be scheduled for maintenance.");
        }
        status = VehicleStatus.MAINTENANCE;
    }

    public void deactivate() {
        if (status == VehicleStatus.ON_TRIP) {
            throw new InvalidOperationException("A vehicle on a trip cannot be deactivated.");
        }
        status = VehicleStatus.INACTIVE;
    }

    @Override
    public int compareTo(Vehicle other) {
        int registrationComparison = registrationNumber.compareToIgnoreCase(other.registrationNumber);
        if (registrationComparison != 0) {
            return registrationComparison;
        }
        return getId().compareTo(other.getId());
    }

    private void requireStatus(VehicleStatus expected, String message) {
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

    private static void validateOdometer(int readingKilometres) {
        if (readingKilometres < 0) {
            throw new ValidationException("Odometer reading cannot be negative.");
        }
    }
}
