package com.logix.saas.company.logistics.repository;

import com.logix.saas.company.logistics.model.Shipment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ShipmentRepository extends JpaRepository<Shipment, Long> {

    @Override
    Optional<Shipment> findById(Long id);
}
