package com.logix.saas.company.logistics.controller;

import com.logix.saas.company.logistics.dto.DriverRequestDTO;
import com.logix.saas.company.logistics.dto.DriverRequestIdDTO;
import com.logix.saas.company.logistics.model.Driver;
import com.logix.saas.company.logistics.model.Vehicle;
import com.logix.saas.company.logistics.service.DriverService;
import com.logix.saas.company.logistics.service.Impl.LogisticManager;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@Controller
@RequestMapping("/drivers")
public class DriverController {
    private final DriverService driverService;
    private final LogisticManager logisticManager;

    public DriverController(DriverService driverService, LogisticManager logisticManager) {
        this.driverService = driverService;
        this.logisticManager = logisticManager;
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("driverRequestDTO", new DriverRequestDTO("", "", "AVAILABLE"));
        return "driver-creation"; // Returns create-driver.html
    }

    @PostMapping("/create-driver")
    public String createDriver(@ModelAttribute("driverRequestDTO") DriverRequestDTO driverRequestDTO, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return "driver-creation";
        }else {
            driverService.createDriver(driverRequestDTO);
            return "redirect:/drivers";
        }
    }

    @GetMapping("/driver-details/{id}")
    public String driverDetails(@PathVariable Long id, Model model) {
        Driver driver = this.driverService.getDriverById(id);
        model.addAttribute("driver",driver);
        return "driver-details";
    }


    @GetMapping
    public String listDrivers(Model model){
        List<Driver> drivers = this.driverService.listDrivers();
        model.addAttribute("drivers",drivers);
        return "driver-list";
    }
}
