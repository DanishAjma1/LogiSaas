package com.logix.saas.company.logistics.service.Impl;

import com.logix.saas.company.logistics.dto.DriverRequestIdDTO;
import com.logix.saas.company.logistics.dto.VehicleLog;
import com.logix.saas.company.logistics.dto.VehicleMaintenanceDTO;
import com.logix.saas.company.logistics.dto.VehicleRequestDTO;
import com.logix.saas.company.logistics.exception.BadRequestException;
import com.logix.saas.company.logistics.model.Driver;
import com.logix.saas.company.logistics.model.Shipment;
import com.logix.saas.company.logistics.model.Vehicle;
import com.logix.saas.company.logistics.repository.VehicleRepository;
import com.logix.saas.company.logistics.service.ShipmentService;
import com.logix.saas.company.logistics.service.VehicleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleServiceImpl(VehicleRepository vehicleRepository, ShipmentService shipmentService) {
        this.vehicleRepository = vehicleRepository;
    }

    @Transactional
    public void createVehicle(VehicleRequestDTO request) {
        if (Objects.equals(request.vehicleModel(), "") || Objects.equals(request.capacityKg(), 0) || Objects.equals(request.plateNumber(), "")) {
            throw new BadRequestException("Vehicle DTO is empty");
        } else {
            String vehicleStatus = "PENDING";
            Vehicle vehicle = new Vehicle(request.plateNumber(), request.vehicleModel(), vehicleStatus, request.capacityKg());
            this.vehicleRepository.save(vehicle);
        }
    }

    public void LogEntries(VehicleMaintenanceDTO vehicleMaintenanceDTO){
        try{

        Vehicle vehicle = this.getVehicleById(vehicleMaintenanceDTO.vehicleId());
        LocalDateTime localDateTime = LocalDateTime.now();
        Timestamp timestamp = Timestamp.valueOf(localDateTime);

        VehicleLog vehicleLog = new VehicleLog();
        vehicleLog.setTimestamp(timestamp);
        vehicleLog.setReason(vehicleMaintenanceDTO.reason());
        vehicleLog.setCharges(vehicleMaintenanceDTO.charges());
        vehicle.getMainLogs().add(vehicleLog);

        this.vehicleRepository.save(vehicle);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void assignDriver(Long vehicleId, Driver driver){
        Vehicle vehicle = this.vehicleRepository.findById(vehicleId).orElseThrow(()-> new IllegalArgumentException("id not foiund"));
        vehicle.setDriver(driver);
        this.vehicleRepository.save(vehicle);
    }

    public Vehicle getVehicleById(Long id) {
        return this.vehicleRepository.findById(id).orElseThrow(()  -> new IllegalArgumentException("Invalid Vehicle Id:" + id));
    }

    @Override
    public List<Vehicle> listVehicles() {
        return this.vehicleRepository.findAll();
    }
}