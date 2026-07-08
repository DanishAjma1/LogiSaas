package com.logix.saas.company.logistics.service.Impl;

import com.logix.saas.company.logistics.model.Driver;
import com.logix.saas.company.logistics.model.Shipment;
import com.logix.saas.company.logistics.model.Vehicle;
import com.logix.saas.company.logistics.service.DriverService;
import com.logix.saas.company.logistics.service.ShipmentService;
import com.logix.saas.company.logistics.service.VehicleService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogisticManager {
    private final ShipmentService shipmentService;
    private final VehicleService vehicleService;
    private  final DriverService driverService;

    public LogisticManager(ShipmentService shipmentService, VehicleService vehicleService, DriverService driverService) {
        this.shipmentService = shipmentService;
        this.vehicleService = vehicleService;
        this.driverService = driverService;
    }

    public List<Vehicle> getVechicles(){
        return this.vehicleService.listVehicles();
    }

    public List<Driver> getDrivers(){
        return this.driverService.listDrivers();
    }

    public Vehicle getVehicleById(Long id) {
        return this.vehicleService.getVehicleById(id);
    }

    public Driver getDriverById(Long id) {
        return this.driverService.getDriverById(id);
    }
}
