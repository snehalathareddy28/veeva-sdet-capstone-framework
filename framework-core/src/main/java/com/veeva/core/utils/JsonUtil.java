package com.veeva.core.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.veeva.core.exceptions.FrameworkException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public final class JsonUtil {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonUtil() {}

    public static String readJsonAsString(String resourcePath) {
        try (InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(resourcePath)) {
            if (is == null) {
                throw new FrameworkException("JSON payload file not found: " + resourcePath);
            }
            return new String(is.readAllBytes(), StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new FrameworkException("Failed to read JSON file: " + resourcePath, e);
        }
    }

    public static <T> T deserialize(String json, Class<T> clazz) {
        try {
            return MAPPER.readValue(json, clazz);
        } catch (Exception e) {
            throw new FrameworkException("Failed to deserialize JSON into " + clazz.getSimpleName(), e);
        }
    }
}
