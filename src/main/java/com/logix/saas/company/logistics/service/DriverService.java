package com.logix.saas.company.logistics.service;

import com.logix.saas.company.logistics.dto.DriverRequestDTO;
import com.logix.saas.company.logistics.model.Driver;
import com.logix.saas.company.logistics.model.Vehicle;

import java.util.List;

public interface DriverService{
    void createDriver(DriverRequestDTO request);
    public List<Driver> listDrivers();
    public Driver getDriverById(Long id);
}
