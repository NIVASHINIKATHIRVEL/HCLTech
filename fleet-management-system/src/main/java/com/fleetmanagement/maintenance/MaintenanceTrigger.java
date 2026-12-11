package com.fleetmanagement.maintenance;

import java.time.LocalDate;

import com.fleetmanagement.model.Vehicle;

public interface MaintenanceTrigger {
    // Both schedule types use this contract, so services can evaluate either strategy uniformly.
    boolean isDue(Vehicle vehicle, LocalDate onDate);
}
