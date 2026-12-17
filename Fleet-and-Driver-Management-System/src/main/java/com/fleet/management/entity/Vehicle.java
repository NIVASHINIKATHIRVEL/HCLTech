
package com.fleet.management.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fleet.management.enums.VehicleStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehicle")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vehicle_id")
    private Long vehicleId;

    @Column(name = "registration_number", nullable = false, length = 20)
    private String registrationNumber;

    @Column(name = "vehicle_type", nullable = false, length = 40)
    private String vehicleType;

    @Column(nullable = false, length = 60)
    private String manufacturer;

    @Column(nullable = false, length = 60)
    private String model;

    @Column(name = "manufacture_year", nullable = false)
    private Integer manufactureYear;

    @Column(name = "capacity_kg", nullable = false, precision = 10, scale = 2)
    private BigDecimal capacityKg;

    @Column(name = "current_odometer", nullable = false)
    private Long currentOdometer;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private VehicleStatus status = VehicleStatus.AVAILABLE;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    protected Vehicle() {
        // Required by JPA
    }

    public Vehicle(
            String registrationNumber,
            String vehicleType,
            String manufacturer,
            String model,
            Integer manufactureYear,
            BigDecimal capacityKg,
            Long currentOdometer) {

        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
        this.manufacturer = manufacturer;
        this.model = model;
        this.manufactureYear = manufactureYear;
        this.capacityKg = capacityKg;
        this.currentOdometer = currentOdometer;
    }

    public Long getVehicleId() {
        return vehicleId;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getModel() {
        return model;
    }

    public Integer getManufactureYear() {
        return manufactureYear;
    }

    public BigDecimal getCapacityKg() {
        return capacityKg;
    }

    public Long getCurrentOdometer() {
        return currentOdometer;
    }

    public VehicleStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

public void markInUse() {
    this.status = VehicleStatus.IN_USE;
}

public void markAvailable() {
    this.status = VehicleStatus.AVAILABLE;
}

public void markUnderMaintenance() {
    this.status = VehicleStatus.MAINTENANCE;
}

public void updateOdometer(Long odometer) {
    if (odometer < this.currentOdometer) {
        throw new IllegalArgumentException(
            "Vehicle odometer cannot decrease");
    }

    this.currentOdometer = odometer;
}
}
