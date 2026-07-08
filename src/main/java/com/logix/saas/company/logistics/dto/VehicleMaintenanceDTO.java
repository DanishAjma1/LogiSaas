package com.logix.saas.company.logistics.dto;

import java.time.LocalDateTime;

public record VehicleMaintenanceDTO(
        Long vehicleId,
        String plateNumber,
        String reason,
        int charges
) {
}
