package com.logix.saas.company.logistics.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "company.logistics")
public record LogisticProperties(
        String baseurl,
        String apiKey
) {
}
