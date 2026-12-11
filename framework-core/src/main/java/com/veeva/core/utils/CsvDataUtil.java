package com.veeva.core.utils;

import com.veeva.core.exceptions.FrameworkException;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

public final class CsvDataUtil {
    private CsvDataUtil() {}

    public static List<Map<String, String>> readActiveRows(String resourcePath) {
        InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(resourcePath);
        if (is == null) {
            throw new FrameworkException("CSV test data file not found: " + resourcePath);
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String headerLine = reader.readLine();
            if (headerLine == null) {
                throw new FrameworkException("CSV file is empty: " + resourcePath);
            }
            String[] headers = headerLine.split(",");
            return reader.lines()
                    .map(line -> line.split(","))
                    .filter(values -> values.length == headers.length && "Y".equalsIgnoreCase(values[values.length - 1].trim()))
                    .map(values -> {
                        Map<String, String> row = new LinkedHashMap<>();
                        for (int i = 0; i < headers.length; i++) {
                            row.put(headers[i].trim(), values[i].trim());
                        }
                        return row;
                    })
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new FrameworkException("Error reading CSV data from: " + resourcePath, e);
        }
    }
}
