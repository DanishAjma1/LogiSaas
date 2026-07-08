package com.logix.saas.company.logistics.dto;

public record DriverRequestDTO(
        String driverName,
        String licenceNumber,
        String driverStatus
) {
}
