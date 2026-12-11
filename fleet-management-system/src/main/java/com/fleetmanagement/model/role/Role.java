package com.fleetmanagement.model.role;

public abstract class Role {
    public abstract String getName();

    public abstract boolean canManageVehicles();

    public abstract boolean canManageDrivers();

    public abstract boolean canAssignTrips();

    public abstract boolean canOperateTrips();
}
