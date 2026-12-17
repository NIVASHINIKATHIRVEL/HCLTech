
package com.fleet.management.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.fleet.management.entity.Maintenance;

public interface MaintenanceRepository
        extends JpaRepository<Maintenance, Long> {

    Page<Maintenance> findByVehicleVehicleId(
        Long vehicleId,
        Pageable pageable
    );

    Page<Maintenance> findByStatus(
        String status,
        Pageable pageable
    );

    boolean existsByVehicleVehicleIdAndStatus(
    Long vehicleId,
    String status
);

boolean existsByVehicleVehicleIdAndStatusAndMaintenanceIdNot(
    Long vehicleId,
    String status,
    Long maintenanceId
);
}
