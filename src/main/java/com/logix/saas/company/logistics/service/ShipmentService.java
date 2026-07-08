package com.logix.saas.company.logistics.service;

import com.logix.saas.company.logistics.dto.shipment.ShipmentRequestDTO;
import com.logix.saas.company.logistics.dto.shipment.ShipmentRequestIdDTO;
import com.logix.saas.company.logistics.model.Shipment;
import com.logix.saas.company.logistics.model.Vehicle;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

public interface ShipmentService {
    void createShipment(ShipmentRequestDTO request);
    public List<Shipment> listShipments();
    public Shipment getShipmentById(Long id);
    void assignVehicle(Long shipmentId, Vehicle vehicle);
}
