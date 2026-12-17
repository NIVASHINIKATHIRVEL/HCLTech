
package com.fleet.management.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "maintenance")
public class Maintenance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "maintenance_id")
    private Long maintenanceId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @Column(name = "maintenance_type", nullable = false, length = 50)
    private String maintenanceType;

    @Column(length = 500)
    private String description;

    @Column(name = "service_date", nullable = false)
    private LocalDate serviceDate;

    @Column(name = "odometer_reading", nullable = false)
    private Long odometerReading;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal cost;

    @Column(name = "service_provider", length = 150)
    private String serviceProvider;

    @Column(nullable = false, length = 20)
    private String status;

    @Column(name = "next_service_date")
    private LocalDate nextServiceDate;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    // Protected no-argument constructor for JPA
    protected Maintenance() {
    }

    // Parameterized constructor
    public Maintenance(
            Vehicle vehicle,
            String maintenanceType,
            String description,
            LocalDate serviceDate,
            Long odometerReading,
            BigDecimal cost,
            String serviceProvider,
            String status,
            LocalDate nextServiceDate) {

        this.vehicle = vehicle;
        this.maintenanceType = maintenanceType;
        this.description = description;
        this.serviceDate = serviceDate;
        this.odometerReading = odometerReading;
        this.cost = cost;
        this.serviceProvider = serviceProvider;
        this.status = status;
        this.nextServiceDate = nextServiceDate;
    }

    // Getters
    public Long getMaintenanceId() {
        return maintenanceId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getMaintenanceType() {
        return maintenanceType;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getServiceDate() {
        return serviceDate;
    }

    public Long getOdometerReading() {
        return odometerReading;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public String getServiceProvider() {
        return serviceProvider;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getNextServiceDate() {
        return nextServiceDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    // Update maintenance status
    public void updateStatus(String status) {
        this.status = status;
    }
}
