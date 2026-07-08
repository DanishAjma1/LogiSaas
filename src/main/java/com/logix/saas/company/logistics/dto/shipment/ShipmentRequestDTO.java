package com.logix.saas.company.logistics.dto.shipment;

import java.time.LocalDate;

public record ShipmentRequestDTO(String trackingNumber,
                                 String destinationCity,
                                 String currentCity,
                                 int loadKg,
                                 LocalDate shipmentDate,
                                 Long vehicle_id,
                                 String shipmentStatus
                                 ) {
//    public ShipmentRequestDTO(String trackingNumber, String destinationCity, String currentCity, int loadKg, LocalDate date) {
//        this.trackingNumber=trackingNumber;
//        this.currentCity=currentCity;
//        this.loadKg=loadKg;
//        this.shipmentDate=shipmentDate();
//    }
}
