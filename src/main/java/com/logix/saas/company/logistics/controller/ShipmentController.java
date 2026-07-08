package com.logix.saas.company.logistics.controller;

import com.logix.saas.company.logistics.dto.shipment.ShipmentRequestDTO;
import com.logix.saas.company.logistics.dto.shipment.ShipmentRequestIdDTO;
import com.logix.saas.company.logistics.model.Shipment;
import com.logix.saas.company.logistics.model.Vehicle;
import com.logix.saas.company.logistics.service.Impl.LogisticManager;
import com.logix.saas.company.logistics.service.ShipmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/shipments")
public class ShipmentController {
    private final ShipmentService shipmentService;
    private final LogisticManager logisticManager;

    public ShipmentController(ShipmentService shipmentService, LogisticManager logisticManager) {
        this.shipmentService = shipmentService;
        this.logisticManager = logisticManager;
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        // Thymeleaf needs this object instance to bind form fields to 'th:object'
        LocalDate date = LocalDate.of(2026, 1, 1);

        model.addAttribute("shipmentRequestDTO", new ShipmentRequestDTO("", "", "", 0, date,0L,""));
        return "shipment-creation"; // Returns create-shipment.html
    }

    @PostMapping("/create-shipment")
    public String createShipment(@ModelAttribute("shipmentRequestDTO") ShipmentRequestDTO shipmentRequestDTO, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return "shipment-creation";
        }else {
            shipmentService.createShipment(shipmentRequestDTO);
            return "redirect:/shipments";
        }
    }

    @GetMapping("/shipment-details/{id}")
    public String shipmentDetails(@PathVariable Long id, Model model) {
        Shipment shipment = this.shipmentService.getShipmentById(id);
        model.addAttribute("shipment",shipment);
        return "shipment-details";
    }

    @GetMapping("/manage-shipment/{id}")
    public String manageShipments(@PathVariable Long id, Model model) {
        Shipment shipment = this.shipmentService.getShipmentById(id);
        model.addAttribute("shipment", shipment);

        List<Vehicle> vehicles = this.logisticManager.getVechicles();
        model.addAttribute("vehicles",vehicles);

        model.addAttribute("shipmentRequestIdDTO", new ShipmentRequestIdDTO(0L, shipment.getId()));

        return "manage-shipment-vehicle";
    }

    @PostMapping("/assign-vehicle")
    public String assignVehicle(@ModelAttribute("shipmentRequestIdDTO" ) ShipmentRequestIdDTO shipmentRequestIdDTO, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return "redirect:/shipments";
        }else {
            Vehicle vehicle = this.logisticManager.getVehicleById(shipmentRequestIdDTO.vehicleId());
            this.shipmentService.assignVehicle(shipmentRequestIdDTO.shipmentId(), vehicle);

            return "redirect:/shipments";
        }
    }

    @GetMapping
    public String listShipments(Model model){
        List<Shipment> shipments = this.shipmentService.listShipments();
        model.addAttribute("shipments",shipments);
        return "shipment-list";
    }
}
