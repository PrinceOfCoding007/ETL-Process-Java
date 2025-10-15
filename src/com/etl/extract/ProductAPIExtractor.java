package com.etl.extract;

import com.etl.model.Product;
import javax.json.*;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.logging.Logger;

public class ProductAPIExtractor {

    private static final Logger logger = Logger.getLogger(ProductAPIExtractor.class.getName());
    private static final String PRODUCT_API_URL = "https://fakestoreapi.com/products";

    public List<Product> extract() throws Exception {
        logger.info("📡 Fetching products from API: " + PRODUCT_API_URL);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(PRODUCT_API_URL))
                .build();

        HttpResponse<InputStream> response = client.send(request, HttpResponse.BodyHandlers.ofInputStream());
        if (response.statusCode() != 200) {
            throw new RuntimeException("Failed to fetch API: " + response.statusCode());
        }

        List<Product> products = new ArrayList<>();
        try (JsonReader reader = Json.createReader(response.body())) {
            JsonArray jsonArray = reader.readArray();
            Random random = new Random();

            for (JsonValue value : jsonArray) {
                JsonObject obj = value.asJsonObject();

                int ProductId = obj.containsKey("id") ? obj.getInt("id") : -1;
                String ProductName = obj.containsKey("title") ? obj.getString("title") : "Unknown";
                String Category = obj.containsKey("category") ? obj.getString("category") : "N/A";
                double Price = obj.containsKey("price") ? obj.getJsonNumber("price").doubleValue() : 0.0;
                int Stock = random.nextInt(100) + 1; // simulate stock
                
              

                Product product = new Product(ProductId, ProductName, Category, Price, Stock);
                products.add(product);
            }
        }

        logger.info("✅ Total Products Fetched: " + products.size());
        return products;
    }
}
