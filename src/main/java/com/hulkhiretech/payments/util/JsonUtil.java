package com.hulkhiretech.payments.util;

import java.util.LinkedHashMap;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class JsonUtil {
    
    private final ObjectMapper objectMapper;
    
    public JsonUtil(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public String prepareFormattedJson(String body) {
        if (body == null || body.isBlank()) {
            throw new RuntimeException("Request body cannot be empty");
        }
       
        try {
            // Parse JSON while preserving order
            LinkedHashMap<String, Object> map =
                    objectMapper.readValue(body, LinkedHashMap.class);
            // Serialize back to JSON
            return objectMapper.writeValueAsString(map);
        } catch (Exception e) {
            log.error("Error while formatting JSON body: {}", e.getMessage(), e);
            throw new RuntimeException("Invalid JSON body");
        }
    }

    public String convertObjectToJson(Object object) {
        try {
            return objectMapper.writeValueAsString(object);
        } catch (Exception e) {
            log.error("Error while converting object to JSON: {}", e.getMessage(), e);
            throw new RuntimeException("JSON serialization failed");
        }
    }

    public <T> T convertJsonToObject(String json, Class<T> valueType) {
        try {
            return objectMapper.readValue(json, valueType);
        } catch (Exception e) {
            log.error("Error while converting JSON to object: {}", e.getMessage(), e);
            throw new RuntimeException("JSON deserialization failed");
        }
    }
}

