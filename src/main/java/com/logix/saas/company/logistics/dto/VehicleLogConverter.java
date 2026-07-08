package com.logix.saas.company.logistics.dto;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

@Converter
public class VehicleLogConverter implements AttributeConverter<List<VehicleLog>,String> {
    private final static ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public String convertToDatabaseColumn(List<VehicleLog> attribute) {
        try {
            if (attribute == null) return "[]";
            // This forces Jackson to convert the record instances into actual JSON strings
            return objectMapper.writeValueAsString(attribute);
        } catch (Exception e) {
            return "[]";
        }
    }

    @Override
    public List<VehicleLog> convertToEntityAttribute(String dbData) {
        try {
            if (dbData == null || dbData.trim().isEmpty() || !dbData.trim().startsWith("[")) {
                return new ArrayList<>();
            }
            return objectMapper.readValue(dbData, new TypeReference<List<VehicleLog>>() {});
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
