package com.logix.saas.company.logistics.service.Impl;

import com.logix.saas.company.logistics.dto.shipment.ShipmentRequestDTO;
import com.logix.saas.company.logistics.dto.shipment.ShipmentRequestIdDTO;
import com.logix.saas.company.logistics.exception.BadRequestException;
import com.logix.saas.company.logistics.model.Shipment;
import com.logix.saas.company.logistics.model.Vehicle;
import com.logix.saas.company.logistics.repository.ShipmentRepository;
import com.logix.saas.company.logistics.service.ShipmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.util.List;
import java.util.Objects;

@Service
public class ShipmentServiceImpl implements ShipmentService {

    private final ShipmentRepository shipmentRepository;


    public ShipmentServiceImpl(ShipmentRepository shipmentRepository) {
        this.shipmentRepository = shipmentRepository;
    }


    @Override
    @Transactional
    public void createShipment(ShipmentRequestDTO request){
        if (Objects.equals(request.shipmentStatus(), "") || Objects.equals(request.destinationCity(), "") || Objects.equals(request.trackingNumber(), "")) {
            throw new BadRequestException("Shipment DTO is empty");
        }else{
            String trackingId = generateTrackingId();
            String shipmentStatus = "PENDING";
            Date date= Date.valueOf(request.shipmentDate());
            Shipment shipment = new Shipment(trackingId, request.destinationCity(), shipmentStatus, date, request.loadKg(),request.currentCity());
            this.shipmentRepository.save(shipment);
        }
    }

    public List<Shipment> listShipments(){
        return this.shipmentRepository.findAll();
    }

    public Shipment getShipmentById(Long id){
        return this.shipmentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("id not found for shipment."));
    }

    public void assignVehicle(Long shipmentId, Vehicle vehicle){
        Shipment shipment = this.getShipmentById(shipmentId);
        shipment.setVehicle(vehicle);
        shipment.setShipmentStatus("LOADED");
        this.shipmentRepository.save(shipment);
    }

    private String generateTrackingId(){
        int randomValue = (int) Math.abs(Math.random() * 1000);
        String vehicle_number = "HED-3432";
        return vehicle_number+'-'+String.valueOf(randomValue);
    }
}
