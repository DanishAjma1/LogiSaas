package com.logix.saas.company.logistics.dto.shipment;

public record ShipmentResponseDTO(String trackingNumber,
                                  String destinationCity,
                                  String shipment_status
) {}
