
CREATE TABLE vehicle (
    vehicle_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    registration_number VARCHAR(20) NOT NULL,
    vehicle_type VARCHAR(40) NOT NULL,
    manufacturer VARCHAR(60) NOT NULL,
    model VARCHAR(60) NOT NULL,
    manufacture_year SMALLINT NOT NULL,
    capacity_kg DECIMAL(10,2) NOT NULL,
    current_odometer BIGINT NOT NULL DEFAULT 0,

    status VARCHAR(20) NOT NULL DEFAULT 'AVAILABLE',

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT uk_vehicle_registration
        UNIQUE (registration_number),

    CONSTRAINT chk_vehicle_year
        CHECK (manufacture_year BETWEEN 1980 AND 2100),

    CONSTRAINT chk_vehicle_capacity
        CHECK (capacity_kg > 0),

    CONSTRAINT chk_vehicle_odometer
        CHECK (current_odometer >= 0),

    CONSTRAINT chk_vehicle_status
        CHECK (status IN ('AVAILABLE', 'IN_USE', 'MAINTENANCE', 'INACTIVE'))
);

USE fleet_management;

CREATE TABLE driver (
    driver_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    full_name VARCHAR(100) NOT NULL,
    phone_number VARCHAR(15) NOT NULL,
    email VARCHAR(100),

    license_number VARCHAR(30) NOT NULL,
    license_expiry_date DATE NOT NULL,

    status VARCHAR(20) NOT NULL DEFAULT 'AVAILABLE',

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT uk_driver_phone UNIQUE (phone_number),

    CONSTRAINT uk_driver_license UNIQUE (license_number),

    CONSTRAINT chk_driver_status
        CHECK (status IN ('AVAILABLE', 'ON_TRIP', 'INACTIVE'))
);

CREATE INDEX idx_driver_license_expiry
ON driver (license_expiry_date);


USE fleet_management;

CREATE TABLE trip (
    trip_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    vehicle_id BIGINT NOT NULL,
    driver_id BIGINT NOT NULL,

    source_location VARCHAR(150) NOT NULL,
    destination_location VARCHAR(150) NOT NULL,

    scheduled_start DATETIME NOT NULL,

    actual_start DATETIME,
    actual_end DATETIME,

    start_odometer BIGINT,
    end_odometer BIGINT,

    status VARCHAR(20) NOT NULL DEFAULT 'ASSIGNED',

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_trip_vehicle
        FOREIGN KEY (vehicle_id)
        REFERENCES vehicle(vehicle_id),

    CONSTRAINT fk_trip_driver
        FOREIGN KEY (driver_id)
        REFERENCES driver(driver_id),

    CONSTRAINT chk_trip_status
        CHECK (status IN (
            'ASSIGNED', 'IN_PROGRESS', 'COMPLETED', 'CANCELLED'
        )),

    CONSTRAINT chk_trip_odometer
        CHECK (
            end_odometer IS NULL
            OR start_odometer IS NULL
            OR end_odometer >= start_odometer
        )
);

CREATE INDEX idx_trip_driver_status
ON trip(driver_id, status);

CREATE INDEX idx_trip_vehicle_status
ON trip(vehicle_id, status);


USE fleet_management;

CREATE TABLE fuel_log (
    fuel_log_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    vehicle_id BIGINT NOT NULL,
    trip_id BIGINT,

    fuel_type VARCHAR(20) NOT NULL,

    quantity_litres DECIMAL(10,2) NOT NULL,
    price_per_litre DECIMAL(10,2) NOT NULL,
    total_cost DECIMAL(12,2) NOT NULL,

    odometer_reading BIGINT NOT NULL,

    fuel_date DATETIME NOT NULL,

    fuel_station VARCHAR(150),

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_fuel_vehicle
        FOREIGN KEY (vehicle_id)
        REFERENCES vehicle(vehicle_id),

    CONSTRAINT fk_fuel_trip
        FOREIGN KEY (trip_id)
        REFERENCES trip(trip_id),

    CONSTRAINT chk_fuel_type
        CHECK (fuel_type IN ('DIESEL', 'PETROL')),

    CONSTRAINT chk_fuel_quantity
        CHECK (quantity_litres > 0),

    CONSTRAINT chk_fuel_price
        CHECK (price_per_litre > 0),

    CONSTRAINT chk_fuel_total
        CHECK (total_cost > 0),

    CONSTRAINT chk_fuel_odometer
        CHECK (odometer_reading >= 0)
);

CREATE INDEX idx_fuel_vehicle_date
ON fuel_log(vehicle_id, fuel_date);

CREATE INDEX idx_fuel_trip
ON fuel_log(trip_id);


USE fleet_management;

CREATE TABLE maintenance (
    maintenance_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    vehicle_id BIGINT NOT NULL,

    maintenance_type VARCHAR(50) NOT NULL,

    description VARCHAR(500),

    service_date DATE NOT NULL,

    odometer_reading BIGINT NOT NULL,

    cost DECIMAL(12,2) NOT NULL DEFAULT 0.00,

    service_provider VARCHAR(150),

    status VARCHAR(20) NOT NULL DEFAULT 'SCHEDULED',

    next_service_date DATE,

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_maintenance_vehicle
        FOREIGN KEY (vehicle_id)
        REFERENCES vehicle(vehicle_id),

    CONSTRAINT chk_maintenance_cost
        CHECK (cost >= 0),

    CONSTRAINT chk_maintenance_odometer
        CHECK (odometer_reading >= 0),

    CONSTRAINT chk_maintenance_status
        CHECK (status IN (
            'SCHEDULED',
            'IN_PROGRESS',
            'COMPLETED',
            'CANCELLED'
        )),

    CONSTRAINT chk_maintenance_dates
        CHECK (
            next_service_date IS NULL
            OR next_service_date >= service_date
        )
);

CREATE INDEX idx_maintenance_vehicle_date
ON maintenance(vehicle_id, service_date);

CREATE INDEX idx_maintenance_status
ON maintenance(status);



USE fleet_management;

CREATE TABLE document (

    document_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    vehicle_id BIGINT,

    driver_id BIGINT,

    document_type VARCHAR(50) NOT NULL,

    document_number VARCHAR(100) NOT NULL,

    issue_date DATE NOT NULL,

    expiry_date DATE NOT NULL,

    issuing_authority VARCHAR(150),

    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_document_vehicle
        FOREIGN KEY (vehicle_id)
        REFERENCES vehicle(vehicle_id),

    CONSTRAINT fk_document_driver
        FOREIGN KEY (driver_id)
        REFERENCES driver(driver_id),

    CONSTRAINT uk_document_number
        UNIQUE (document_number),

    CONSTRAINT chk_document_owner
        CHECK (
            (vehicle_id IS NOT NULL AND driver_id IS NULL)
            OR
            (vehicle_id IS NULL AND driver_id IS NOT NULL)
        ),

    CONSTRAINT chk_document_dates
        CHECK (expiry_date >= issue_date),

    CONSTRAINT chk_document_type
        CHECK (document_type IN (
            'RC',
            'INSURANCE',
            'PUC',
            'PERMIT',
            'DRIVING_LICENSE',
            'FITNESS_CERTIFICATE',
            'OTHER'
        )),

    CONSTRAINT chk_document_status
        CHECK (status IN (
            'ACTIVE',
            'EXPIRED',
            'RENEWED',
            'CANCELLED'
        ))
);

CREATE INDEX idx_document_vehicle
ON document(vehicle_id);

CREATE INDEX idx_document_driver
ON document(driver_id);

CREATE INDEX idx_document_expiry
ON document(expiry_date);

CREATE INDEX idx_document_status_expiry
ON document(status, expiry_date);


USE fleet_management;

CREATE TABLE alert (
    alert_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    vehicle_id BIGINT,
    driver_id BIGINT,
    document_id BIGINT,

    alert_type VARCHAR(50) NOT NULL,
    message VARCHAR(500) NOT NULL,

    alert_date DATETIME NOT NULL,

    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_alert_vehicle
        FOREIGN KEY (vehicle_id)
        REFERENCES vehicle(vehicle_id),

    CONSTRAINT fk_alert_driver
        FOREIGN KEY (driver_id)
        REFERENCES driver(driver_id),

    CONSTRAINT fk_alert_document
        FOREIGN KEY (document_id)
        REFERENCES document(document_id),

    CONSTRAINT chk_alert_type
        CHECK (alert_type IN (
            'DOCUMENT_EXPIRY',
            'LICENSE_EXPIRY',
            'MAINTENANCE_DUE',
            'DOCUMENT_EXPIRED'
        )),

    CONSTRAINT chk_alert_status
        CHECK (status IN (
            'PENDING',
            'ACKNOWLEDGED',
            'RESOLVED'
        ))
);

CREATE INDEX idx_alert_status
    ON alert(status);

CREATE INDEX idx_alert_date
    ON alert(alert_date);

CREATE INDEX idx_alert_vehicle
    ON alert(vehicle_id);

CREATE INDEX idx_alert_driver
    ON alert(driver_id);
