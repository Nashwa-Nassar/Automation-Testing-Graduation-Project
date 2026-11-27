package com.orangehrm.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

public final class JsonDataReader {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static final JsonNode ROOT;

    static {
        try (InputStream in = JsonDataReader.class.getClassLoader().getResourceAsStream("testdata.json")) {
            if (in == null) throw new IllegalStateException("testdata.json not found on classpath");
            ROOT = MAPPER.readTree(in);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read testdata.json", e);
        }
    }

    private JsonDataReader() {}

    private static List<Map<String, String>> rows(String key) {
        JsonNode node = ROOT.get(key);
        if (node == null) throw new IllegalArgumentException("No test data under key: " + key);
        return MAPPER.convertValue(node, new TypeReference<List<Map<String, String>>>() {});
    }

    /** Shape needed by a TestNG @DataProvider: one Map per row. */
    public static Object[][] provider(String key) {
        List<Map<String, String>> list = rows(key);
        Object[][] data = new Object[list.size()][1];
        for (int i = 0; i < list.size(); i++) data[i][0] = list.get(i);
        return data;
    }

    public static Map<String, String> first(String key) {
        return rows(key).get(0);
    }
}
