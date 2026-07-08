package com.logix.saas.company.logistics.dto;

import java.time.LocalDate;

public record VehicleRequestDTO(
        String plateNumber,
        String vehicleModel,
        String vehicleStatus,
        int capacityKg
) {
}
