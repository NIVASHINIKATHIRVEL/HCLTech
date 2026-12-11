package com.fleetmanagement.model.role;

public final class FleetManagerRole extends Role {
    @Override
    public String getName() {
        return "FLEET_MANAGER";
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
        return false;
    }
}
