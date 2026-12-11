package com.fleetmanagement.maintenance;

import java.time.LocalDate;

import com.fleetmanagement.exception.ValidationException;
import com.fleetmanagement.model.Vehicle;

public final class KilometreBasedMaintenance implements MaintenanceTrigger {
    private final int dueAtOdometerKilometres;

    public KilometreBasedMaintenance(int dueAtOdometerKilometres) {
        if (dueAtOdometerKilometres < 0) {
            throw new ValidationException("Maintenance odometer threshold cannot be negative.");
        }
        this.dueAtOdometerKilometres = dueAtOdometerKilometres;
    }

    public int getDueAtOdometerKilometres() {
        return dueAtOdometerKilometres;
    }

    @Override
    public boolean isDue(Vehicle vehicle, LocalDate onDate) {
        if (vehicle == null || onDate == null) {
            throw new ValidationException("Vehicle and comparison date are required.");
        }
        return vehicle.getOdometerKilometres() >= dueAtOdometerKilometres;
    }
}
