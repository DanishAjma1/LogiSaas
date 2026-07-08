package com.logix.saas.company.logistics.auth;

public record LoginDTO(
        String email,
        String password
) {
}
