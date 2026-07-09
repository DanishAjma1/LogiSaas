INSERT INTO companies (id,company_name) VALUES('gujrat-fans','Gujrat fans'),('danish-traders','Danish Traders');
Insert INTO users(email,password,role,tenant_id) VALUES ('joe@example.com','$2a$10$q2zlhfmF/Y1di/kI7Nt2Hu5rGTiZ.FF5AXCaoxCyxTMOWHrwFvNhW','ROLE_ADMIN','gujrat-fans'),('danishajmalbutt@gmail.com',null,'ROLE_USER','gujrat-fans');
-- Insert Mock Drivers
INSERT INTO drivers (driver_name, license_number, driver_status) VALUES
('John Doe', 'DL-98234-X', 'AVAILABLE'),
('Jane Smith', 'DL-11029-Y', 'ON_TRIP');

-- Insert Mock Vehicles
INSERT INTO vehicles (plate_number, vehicle_model, capacity_kg, vehicle_status,driver_id,tenant_id) VALUES
('DK-88-AAA', 'Volvo FH16 Truck', 18000, 'AVAILABLE',1,'gujrat-fans'),
('DK-12-BBB', 'Ford Transit Van', 3500,'AVAILABLE',2, 'danish-traders');

-- Insert Mock Shipments
INSERT INTO shipments (tracking_number,vehicle_id,current_city, destination_city,load_kg,shipment_date, shipment_status) VALUES
('TRK-2026-001',null,'Berlin', 'Copenhagen',10000,'2029-05-18', 'PENDING'),
('TRK-2026-002',null,'Fulda','Aarhus',15000,'2027-06-16', 'IN_TRANSIT');

INSERT INTO vehicle_main_logs (vehicle_id, reason, timestamp, charges) VALUES
(1, 'Oil Change', '2026-07-07 10:00:00', 75.50),
(1, 'Brake Replacement', '2026-07-07 14:30:00', 220.00),
(2, 'Tire Rotation', '2026-07-05 09:15:00', 45.00);