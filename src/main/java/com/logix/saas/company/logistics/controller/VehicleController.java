package com.logix.saas.company.logistics.controller;

import com.logix.saas.company.logistics.dto.*;
import com.logix.saas.company.logistics.dto.shipment.ShipmentRequestDTO;
import com.logix.saas.company.logistics.dto.shipment.ShipmentRequestIdDTO;
import com.logix.saas.company.logistics.exception.BadRequestException;
import com.logix.saas.company.logistics.model.Driver;
import com.logix.saas.company.logistics.model.Shipment;
import com.logix.saas.company.logistics.model.Vehicle;
import com.logix.saas.company.logistics.service.Impl.LogisticManager;
import com.logix.saas.company.logistics.service.VehicleService;
import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/vehicles")
public class VehicleController {
    private final VehicleService vehicleService;
    private final LogisticManager logisticManager;

    public VehicleController(VehicleService vehicleService, LogisticManager logisticManager) {
        this.vehicleService = vehicleService;
        this.logisticManager = logisticManager;
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("vehicleRequestDTO", new VehicleRequestDTO("", "", "", 0));
        return "vehicle-creation";
    }

    @GetMapping("/maintenance")
    public String maintenanceLogs(Model model) {
        List<Vehicle> vehicles = this.vehicleService.listVehicles();
        model.addAttribute("vehicleMaintenanceDTO", new VehicleMaintenanceDTO(0L,"", "", 0));

        // Fix: Using println instead of print ensures neat formatting
        vehicles.forEach(vehicle -> {
            System.out.println("Vehicle ID " + vehicle.getId() + " Logs: " + vehicle.getMainLogs());
        });

        model.addAttribute("vehicles", vehicles);
        return "maintenance-logs";
    }


    @PostMapping("/log-entries")
    public String LogEntries(@ModelAttribute("vehicleMaintenanceDTO") VehicleMaintenanceDTO vehicleMaintenanceDTO, BindingResult bindingResult) {
        if(bindingResult.hasErrors()){
            throw new BadRequestException("Enter the fields..");
        }
        this.vehicleService.LogEntries(vehicleMaintenanceDTO);
        return "maintenance-logs"; // Returns create-shipment.html
    }
    @PostMapping("/create-vehicle")
    public String createShipment(@ModelAttribute("vehicleRequestDTO") VehicleRequestDTO vehicleRequestDTO, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return "vehicle-creation";
        }else {
            vehicleService.createVehicle(vehicleRequestDTO);
            return "redirect:/vehicles";
        }
    }

    @GetMapping("/vehicle-details/{id}")
    public String vehicleDetails(@PathVariable Long id, Model model) {
        Vehicle vehicle = this.vehicleService.getVehicleById(id);
        model.addAttribute("vehicle",vehicle);
        return "vehicle-details";
    }

    @GetMapping("/manage-driver/{id}")
    public String manageVehicle(@PathVariable Long id, Model model) {
        Vehicle vehicle = this.vehicleService.getVehicleById(id);
        model.addAttribute("vehicle", vehicle);

        List<Driver> drivers = this.logisticManager.getDrivers();
        model.addAttribute("drivers",drivers);

        model.addAttribute("vehicleRequestIdDTO", new VehicleRequestIdDTO(vehicle.getId(), 0L));

        return "manage-driver-vehicle";
    }

    @PostMapping("/assign-driver")
    public String assignDriver(@ModelAttribute("vehicleRequestIdDTO" ) VehicleRequestIdDTO vehicleRequestIdDTO, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return "redirect:/drivers";
        }else {
            Driver driver = this.logisticManager.getDriverById(vehicleRequestIdDTO.driverId());
            this.vehicleService.assignDriver(vehicleRequestIdDTO.vehicleId(), driver);

            return "redirect:/drivers";
        }
    }

    @GetMapping
    public String listVehicles(Model model){
        List<Vehicle> vehicles = this.vehicleService.listVehicles();
        model.addAttribute("vehicles",vehicles);
        return "vehicle-list";
    }
}
