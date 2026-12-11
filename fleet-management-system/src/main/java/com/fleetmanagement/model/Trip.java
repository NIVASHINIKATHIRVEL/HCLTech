package com.fleetmanagement.model;

import java.time.LocalDate;
import java.util.UUID;

import com.fleetmanagement.exception.InvalidOperationException;
import com.fleetmanagement.exception.ValidationException;

public class Trip extends BaseEntity {
    private final UUID vehicleId;
    private final UUID driverId;
    private final LocalDate plannedDate;
    private TripStatus status;
    private Integer startingOdometerKilometres;
    private Integer endingOdometerKilometres;

    public Trip(UUID vehicleId, UUID driverId, LocalDate plannedDate) {
        if (vehicleId == null || driverId == null) {
            throw new ValidationException("A trip must have a vehicle and a driver.");
        }
        if (plannedDate == null) {
            throw new ValidationException("Trip planned date cannot be null.");
        }
        this.vehicleId = vehicleId;
        this.driverId = driverId;
        this.plannedDate = plannedDate;
        this.status = TripStatus.PLANNED;
    }

    public UUID getVehicleId() {
        return vehicleId;
    }

    public UUID getDriverId() {
        return driverId;
    }

    public LocalDate getPlannedDate() {
        return plannedDate;
    }

    public TripStatus getStatus() {
        return status;
    }

    public Integer getStartingOdometerKilometres() {
        return startingOdometerKilometres;
    }

    public Integer getEndingOdometerKilometres() {
        return endingOdometerKilometres;
    }

    public void start(int startingReadingKilometres) {
        requireStatus(TripStatus.PLANNED, "Only a planned trip can be started.");
        validateOdometer(startingReadingKilometres);
        startingOdometerKilometres = startingReadingKilometres;
        status = TripStatus.IN_PROGRESS;
    }

    public void complete(int endingReadingKilometres) {
        requireStatus(TripStatus.IN_PROGRESS, "Only an active trip can be completed.");
        validateOdometer(endingReadingKilometres);
        if (endingReadingKilometres < startingOdometerKilometres) {
            throw new InvalidOperationException("Ending odometer reading cannot be less than the starting reading.");
        }
        endingOdometerKilometres = endingReadingKilometres;
        status = TripStatus.COMPLETED;
    }

    public int getDistanceKilometres() {
        requireStatus(TripStatus.COMPLETED, "Trip distance is available after the trip is completed.");
        return endingOdometerKilometres - startingOdometerKilometres;
    }

    public void cancel() {
        if (status != TripStatus.PLANNED) {
            throw new InvalidOperationException("Only a planned trip can be cancelled.");
        }
        status = TripStatus.CANCELLED;
    }

    private void requireStatus(TripStatus expected, String message) {
        if (status != expected) {
            throw new InvalidOperationException(message);
        }
    }

    private static void validateOdometer(int readingKilometres) {
        if (readingKilometres < 0) {
            throw new ValidationException("Odometer reading cannot be negative.");
        }
    }
}
