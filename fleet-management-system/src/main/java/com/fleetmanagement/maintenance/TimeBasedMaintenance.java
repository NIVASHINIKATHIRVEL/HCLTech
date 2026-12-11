package com.fleetmanagement.maintenance;

import java.time.LocalDate;

import com.fleetmanagement.exception.ValidationException;
import com.fleetmanagement.model.Vehicle;

public final class TimeBasedMaintenance implements MaintenanceTrigger {
    private final LocalDate dueDate;

    public TimeBasedMaintenance(LocalDate dueDate) {
        if (dueDate == null) {
            throw new ValidationException("Maintenance due date cannot be null.");
        }
        this.dueDate = dueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    @Override
    public boolean isDue(Vehicle vehicle, LocalDate onDate) {
        if (vehicle == null || onDate == null) {
            throw new ValidationException("Vehicle and comparison date are required.");
        }
        return !dueDate.isAfter(onDate);
    }
}
