package com.fleetmanagement.model.role;

public final class DriverRole extends Role {
    @Override
    public String getName() {
        return "DRIVER";
    }

    @Override
    public boolean canManageVehicles() {
        return false;
    }

    @Override
    public boolean canManageDrivers() {
        return false;
    }

    @Override
    public boolean canAssignTrips() {
        return false;
    }

    @Override
    public boolean canOperateTrips() {
        return true;
    }
}
