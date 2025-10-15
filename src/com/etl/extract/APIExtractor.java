package com.etl.extract;

import com.etl.model.UserRecord;
import com.etl.util.LogUtil;

import javax.json.*;
import java.io.StringReader;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class APIExtractor {
    private static final String API_URL = "https://jsonplaceholder.typicode.com/users";
    private static final Logger logger = LogUtil.getLogger(APIExtractor.class.getName());

    public List<UserRecord> extract() throws Exception {
        logger.info("Calling API: " + API_URL);
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        String json = response.body();

        List<UserRecord> users = new ArrayList<>();
        try (JsonReader reader = Json.createReader(new StringReader(json))) {
            JsonArray arr = reader.readArray();
            for (JsonObject obj : arr.getValuesAs(JsonObject.class)) {
                UserRecord user = new UserRecord();
                user.setId(obj.getInt("id"));
                user.setName(obj.getString("name"));
                user.setEmail(obj.getString("email"));

                UserRecord.Address address = new UserRecord.Address();
                JsonObject addrObj = obj.getJsonObject("address");
                if (addrObj != null && addrObj.containsKey("city")) {
                    address.setCity(addrObj.getString("city"));
                }
                user.setAddress(address);

                users.add(user);
            }
        }

        // Log extracted data as table
        logger.info("Extracted Data:");
        String header = String.format("%-5s | %-20s | %-25s | %-15s", "ID", "Name", "Email", "City");
        logger.info(header);
        logger.info("---------------------------------------------------------------------");
        for (UserRecord u : users) {
            logger.info(String.format("%-5d | %-20s | %-25s | %-15s",
                    u.getId(),
                    u.getName(),
                    u.getEmail(),
                    u.getAddress() != null ? u.getAddress().getCity() : "N/A"));
        }

        return users;
    }
}
