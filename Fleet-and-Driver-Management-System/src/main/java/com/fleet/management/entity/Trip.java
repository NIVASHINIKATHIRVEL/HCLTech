
package com.fleet.management.entity;

import java.time.LocalDateTime;

import com.fleet.management.enums.TripStatus;

import jakarta.persistence.*;

@Entity
@Table(name = "trip")
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "trip_id")
    private Long tripId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "driver_id", nullable = false)
    private Driver driver;

    @Column(name = "source_location", nullable = false, length = 150)
    private String sourceLocation;

    @Column(name = "destination_location", nullable = false, length = 150)
    private String destinationLocation;

    @Column(name = "scheduled_start", nullable = false)
    private LocalDateTime scheduledStart;

    @Column(name = "actual_start")
    private LocalDateTime actualStart;

    @Column(name = "actual_end")
    private LocalDateTime actualEnd;

    @Column(name = "start_odometer")
    private Long startOdometer;

    @Column(name = "end_odometer")
    private Long endOdometer;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TripStatus status = TripStatus.ASSIGNED;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    protected Trip() {
    }

    public Trip(
            Vehicle vehicle,
            Driver driver,
            String sourceLocation,
            String destinationLocation,
            LocalDateTime scheduledStart) {

        this.vehicle = vehicle;
        this.driver = driver;
        this.sourceLocation = sourceLocation;
        this.destinationLocation = destinationLocation;
        this.scheduledStart = scheduledStart;
    }

    public Long getTripId() {
        return tripId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Driver getDriver() {
        return driver;
    }

    public String getSourceLocation() {
        return sourceLocation;
    }

    public String getDestinationLocation() {
        return destinationLocation;
    }

    public LocalDateTime getScheduledStart() {
        return scheduledStart;
    }

    public LocalDateTime getActualStart() {
        return actualStart;
    }

    public LocalDateTime getActualEnd() {
        return actualEnd;
    }

    public Long getStartOdometer() {
        return startOdometer;
    }

    public Long getEndOdometer() {
        return endOdometer;
    }

    public TripStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void startTrip(Long odometer) {

    if (this.status != TripStatus.ASSIGNED) {
        throw new IllegalStateException(
            "Only assigned trips can be started");
    }

    if (odometer < vehicle.getCurrentOdometer()) {
        throw new IllegalArgumentException(
            "Starting odometer cannot be less than vehicle's current odometer");
    }

    this.startOdometer = odometer;
    this.actualStart = LocalDateTime.now();
    this.status = TripStatus.IN_PROGRESS;
}

public void completeTrip(Long odometer) {

    if (this.status != TripStatus.IN_PROGRESS) {
        throw new IllegalStateException(
            "Only trips in progress can be completed");
    }

    if (odometer < this.startOdometer) {
        throw new IllegalArgumentException(
            "Ending odometer cannot be less than starting odometer");
    }

    this.endOdometer = odometer;
    this.actualEnd = LocalDateTime.now();
    this.status = TripStatus.COMPLETED;
}

public Long getDistanceTravelled() {

    if (this.startOdometer == null || this.endOdometer == null) {
        return null;
    }

    return this.endOdometer - this.startOdometer;
}

}
