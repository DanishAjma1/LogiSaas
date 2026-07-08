package com.logix.saas.company.logistics.service;

import com.logix.saas.company.logistics.dto.DriverRequestIdDTO;
import com.logix.saas.company.logistics.dto.VehicleMaintenanceDTO;
import com.logix.saas.company.logistics.dto.VehicleRequestDTO;
import com.logix.saas.company.logistics.dto.VehicleRequestIdDTO;
import com.logix.saas.company.logistics.model.Driver;
import com.logix.saas.company.logistics.model.Shipment;
import com.logix.saas.company.logistics.model.Vehicle;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

public interface VehicleService {
    @Transactional
    public void createVehicle(VehicleRequestDTO request);
    public Vehicle getVehicleById(Long id);
    public List<Vehicle> listVehicles();
    public void assignDriver(Long vehicleId, Driver driver);
    public void LogEntries(VehicleMaintenanceDTO vehicleMaintenanceDTO);
}
