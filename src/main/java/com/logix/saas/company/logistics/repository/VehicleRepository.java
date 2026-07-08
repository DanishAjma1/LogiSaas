package com.logix.saas.company.logistics.repository;

import com.logix.saas.company.logistics.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    List<Vehicle> findAllByVehicleStatus(String vehicleStatus);
}
