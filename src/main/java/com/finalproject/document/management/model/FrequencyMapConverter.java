package com.finalproject.document.management.model;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@Converter
public class FrequencyMapConverter implements
        AttributeConverter<Map<Integer, Map<String, Set<String>>>, String> {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    @Override
    public String convertToDatabaseColumn(
            Map<Integer, Map<String, Set<String>>> attribute) {

        if (attribute == null) {
            return "{}";
        }

        try {
            return OBJECT_MAPPER.writeValueAsString(attribute);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException(
                    "Error converting frequency map to JSON", e);
        }
    }

    @Override
    public Map<Integer, Map<String, Set<String>>> convertToEntityAttribute(
            String dbData) {

        if (dbData == null || dbData.isBlank()) {
            return new HashMap<>();
        }

        try {
            return OBJECT_MAPPER.readValue(
                    dbData,
                    new TypeReference<Map<Integer, Map<String, Set<String>>>>() {}
            );
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException(
                    "Error converting JSON to frequency map", e);
        }
    }
}