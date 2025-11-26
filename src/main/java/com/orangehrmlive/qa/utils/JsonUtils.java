package com.orangehrmlive.qa.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

public class JsonUtils {
    private static final ObjectMapper mapper = new ObjectMapper();


    public static JsonNode loadJson(String filePath) {
        try { return mapper.readTree(new File(filePath)); }
        catch (Exception e) { throw new RuntimeException(e); }
    }


    public static String getValue(String filePath, String path) {
        try {
            JsonNode node = loadJson(filePath);
            String[] keys = path.split("\\.");
            for (String key : keys) node = node.get(key);
            return node.asText();
        } catch (Exception e) { throw new RuntimeException("Invalid JSON path: " + path); }
    }

}
