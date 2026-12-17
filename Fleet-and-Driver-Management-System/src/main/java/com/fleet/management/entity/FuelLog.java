
package com.fleet.management.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "fuel_log")
public class FuelLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "fuel_log_id")
    private Long fuelLogId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trip_id")
    private Trip trip;

    @Column(name = "fuel_type", nullable = false, length = 20)
    private String fuelType;

    @Column(name = "quantity_litres", nullable = false, precision = 10, scale = 2)
    private BigDecimal quantityLitres;

    @Column(name = "price_per_litre", nullable = false, precision = 10, scale = 2)
    private BigDecimal pricePerLitre;

    @Column(name = "total_cost", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalCost;

    @Column(name = "odometer_reading", nullable = false)
    private Long odometerReading;

    @Column(name = "fuel_date", nullable = false)
    private LocalDateTime fuelDate;

    @Column(name = "fuel_station", length = 150)
    private String fuelStation;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    protected FuelLog() {
    }

    public FuelLog(
            Vehicle vehicle,
            Trip trip,
            String fuelType,
            BigDecimal quantityLitres,
            BigDecimal pricePerLitre,
            BigDecimal totalCost,
            Long odometerReading,
            LocalDateTime fuelDate,
            String fuelStation) {

        this.vehicle = vehicle;
        this.trip = trip;
        this.fuelType = fuelType;
        this.quantityLitres = quantityLitres;
        this.pricePerLitre = pricePerLitre;
        this.totalCost = totalCost;
        this.odometerReading = odometerReading;
        this.fuelDate = fuelDate;
        this.fuelStation = fuelStation;
    }

    public Long getFuelLogId() {
        return fuelLogId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Trip getTrip() {
        return trip;
    }

    public String getFuelType() {
        return fuelType;
    }

    public BigDecimal getQuantityLitres() {
        return quantityLitres;
    }

    public BigDecimal getPricePerLitre() {
        return pricePerLitre;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public Long getOdometerReading() {
        return odometerReading;
    }

    public LocalDateTime getFuelDate() {
        return fuelDate;
    }

    public String getFuelStation() {
        return fuelStation;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
