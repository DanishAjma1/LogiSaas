package com.logix.saas.company.logistics.auth;

public record RegistrationDTO(
                        String companyName,
                        String tenantId,
                        String adminEmail,
                        String adminPassword
){}
