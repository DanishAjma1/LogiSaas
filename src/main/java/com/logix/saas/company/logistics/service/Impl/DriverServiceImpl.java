package com.logix.saas.company.logistics.service.Impl;

import com.logix.saas.company.logistics.dto.DriverRequestDTO;
import com.logix.saas.company.logistics.model.Driver;
import com.logix.saas.company.logistics.model.Vehicle;
import com.logix.saas.company.logistics.repository.DriverRepository;
import com.logix.saas.company.logistics.service.DriverService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverServiceImpl implements DriverService {
    private final DriverRepository driverRepository;

    public DriverServiceImpl(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    @Override
    public void createDriver(DriverRequestDTO request) {
        Driver driver = new Driver(request.driverName(),request.licenceNumber(), "AVAILABLE");
        this.driverRepository.save(driver);
    }

    @Override
    public List<Driver> listDrivers() {
        return this.driverRepository.findAll();
    }

    @Override
    public Driver getDriverById(Long id) {
        return this.driverRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("id not found"));
    }

}
