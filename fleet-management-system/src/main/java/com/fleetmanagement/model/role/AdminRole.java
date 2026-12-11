package com.fleetmanagement.model.role;

public final class AdminRole extends Role {
    @Override
    public String getName() {
        return "ADMIN";
    }

    @Override
    public boolean canManageVehicles() {
        return true;
    }

    @Override
    public boolean canManageDrivers() {
        return true;
    }

    @Override
    public boolean canAssignTrips() {
        return true;
    }

    @Override
    public boolean canOperateTrips() {
        return true;
    }
}
