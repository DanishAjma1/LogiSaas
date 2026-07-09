package com.logix.saas.company.logistics.controller;

import com.logix.saas.company.logistics.service.DriverService;
import com.logix.saas.company.logistics.service.ShipmentService;
import com.logix.saas.company.logistics.service.VehicleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RootController {
    private final ShipmentService shipmentService;
    private final VehicleService vehicleService;

    public RootController(ShipmentService shipmentService, VehicleService vehicleService) {
        this.shipmentService = shipmentService;
        this.vehicleService = vehicleService;
    }

    @GetMapping
    public String rootPage(){
        return "index";
    }

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        model.addAttribute("totalShipmentsCount", 2);
        model.addAttribute("activeVehiclesCount", 4);
        model.addAttribute("availableDriversCount", 5);

        model.addAttribute("shipments", shipmentService.listShipments());
        model.addAttribute("vehicles", vehicleService.listVehicles());
        return "dashboard";
    }
}
