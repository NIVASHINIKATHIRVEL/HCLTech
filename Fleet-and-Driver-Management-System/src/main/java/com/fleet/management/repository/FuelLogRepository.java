
package com.fleet.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.fleet.management.entity.FuelLog;

public interface FuelLogRepository
        extends JpaRepository<FuelLog, Long> {

    Page<FuelLog> findByVehicleVehicleId(
        Long vehicleId,
        Pageable pageable
    );
}
