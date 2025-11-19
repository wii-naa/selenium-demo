package id.anteraja.selenium.properties;

import id.anteraja.selenium.utils.ConfigReader;
import io.qameta.allure.internal.shadowed.jackson.databind.JsonNode;
import io.qameta.allure.internal.shadowed.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class JsonParser {

    public static JsonNode callURLandParse() throws Exception {
        URL url = new URL(ConfigReader.loadAppConfig().getProperty("configuration"));
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        if (conn.getResponseCode() != 200){
            throw new RuntimeException("HTTP GET Request failed with error code= "+conn.getResponseCode());
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()))){
            StringBuilder jsonData = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                jsonData.append(line);
            }
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readTree(jsonData.toString());
            //parse JSON response as JsonNode
        }
    }

    public static String getConfigValue(JsonNode json, String configName, String key) {

        JsonNode results = json.path("page").path("result");
        for (JsonNode result : results) {
            if (result.path("name").asText().equalsIgnoreCase(configName)) {
                String valueField = result.path("value").asText();
                String[] lines = valueField.split("\n");
                for (String line : lines) {
                    if (line.startsWith(key + "=")) {
                        return getValue(line);
                    }
                }
            }
        }
        return null;
    }

    public ApplicationConfig getApplicationConfig() {

        JsonNode jsonResponse;
        try {
            jsonResponse = JsonParser.callURLandParse();
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse JSON response", e);
        }
        String user = JsonParser.getConfigValue(jsonResponse, "application.properties", "enterprise.valid.user");
        String pass = JsonParser.getConfigValue(jsonResponse, "application.properties", "enterprise.valid.pass");
        String invalidUser = JsonParser.getConfigValue(jsonResponse, "application.properties", "enterprise.invalid.user");
        String invalidPass = JsonParser.getConfigValue(jsonResponse, "application.properties", "enterprise.invalid.pass");
        String gettimeout = JsonParser.getConfigValue(jsonResponse, "application.properties", "enterprise.time.out");
        return new ApplicationConfig(user, pass, invalidUser, invalidPass, gettimeout);
    }

    private static String getValue(String line){
        String[] parts = line.split("=", 2);
        return parts.length > 1 ? parts[1].trim() : "";
    }

}
