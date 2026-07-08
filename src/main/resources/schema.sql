-- Create Drivers Table
DROP TABLE IF EXISTS shipments;
DROP TABLE IF EXISTS vehicles;
DROP TABLE IF EXISTS drivers;
DROP TABLE IF EXISTS companies;
DROP TABLE IF EXISTS users;

CREATE TABLE companies (
   id VARCHAR(50) PRIMARY KEY,
   company_name VARCHAR(100) NOT NULL,
   created_at DATE DEFAULT CURRENT_DATE
);

-- 2. The Users Table (Bound to a Company)
CREATE TABLE users (
   id SERIAL PRIMARY KEY,
   email VARCHAR(255) NOT NULL UNIQUE,
   password VARCHAR(255) NOT NULL,
   role VARCHAR(50) NOT NULL, -- e.g., 'ROLE_ADMIN', 'ROLE_DISPATCHER'
   tenant_id VARCHAR(50) NOT NULL,
   CONSTRAINT fk_user_company FOREIGN KEY (tenant_id) REFERENCES companies(id)
);

CREATE TABLE drivers (
   id SERIAL PRIMARY KEY,
   driver_name VARCHAR(100) NOT NULL,
    license_number VARCHAR(50) NOT NULL UNIQUE,
    driver_status VARCHAR(20) NOT NULL
    );

-- Create Vehicles Table
CREATE TABLE vehicles (
    id SERIAL PRIMARY KEY,
    plate_number VARCHAR(20) NOT NULL UNIQUE,
    vehicle_model VARCHAR(50) NOT NULL,
    vehicle_status VARCHAR(20) NOT NULL,
    tenant_id VARCHAR(50),
    capacity_kg INT NOT NULL,
    driver_id Long,
    CONSTRAINT fk_vehicle_driver FOREIGN KEY(driver_id) references drivers(id)
    );

CREATE TABLE vehicle_main_logs (
   vehicle_id BIGINT NOT NULL,
   reason VARCHAR(255),
   timestamp TIMESTAMP,
   charges DOUBLE PRECISION,
   FOREIGN KEY (vehicle_id) REFERENCES vehicles(id) ON DELETE CASCADE
);

-- Create Shipments Table
CREATE TABLE shipments (
     id SERIAL PRIMARY KEY,
    current_city VARCHAR(100) NOT NULL,
     tracking_number VARCHAR(50) NOT NULL UNIQUE,
     load_kg INT NOT NULL,
     shipment_date Date NOT NULL,
    destination_city VARCHAR(100) NOT NULL,
    shipment_status VARCHAR(20) NOT NULL,
    vehicle_id Long,
    CONSTRAINT fk_shipment_vehicle FOREIGN KEY (vehicle_id) references vehicles(id)
    );