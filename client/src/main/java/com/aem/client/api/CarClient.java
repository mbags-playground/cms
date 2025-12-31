package com.aem.client.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

public class CarClient {

    /** Base URL of the API server. */
    private final String baseUrl;
    
    /** Internal HTTP client for making requests. */
    private final HttpClient httpClient;
    
    /** Object mapper for JSON serialization/deserialization. */
    private final ObjectMapper objectMapper;

    /**
     * Initializes the client with a target base URL.
     * @param baseUrl the server URL (e.g., http://localhost:8080)
     */
    public CarClient(String baseUrl) {
        this.baseUrl = baseUrl;
        this.httpClient = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
    }

    /**
     * Sends a request to create a new car.
     *
     * @param brand car brand
     * @param model car model
     * @param year car year
     * @return the raw JSON response
     * @throws IOException if I/O error occurs
     * @throws InterruptedException if request is interrupted
     */
    public String createCar(String brand, String model, int year) throws IOException, InterruptedException {
        Map<String, Object> payload = new HashMap<>();
        payload.put("brand", brand);
        payload.put("model", model);
        payload.put("year", year);

        String json = objectMapper.writeValueAsString(payload);
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/api/cars"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        return checkStatus(response);
    }

    /**
     * Sends a request to add a fuel entry.
     *
     * @param carId ID of the car
     * @param liters amount of fuel
     * @param price total price
     * @param odometer current odometer
     * @return the raw JSON response
     * @throws IOException if I/O error occurs
     * @throws InterruptedException if request is interrupted
     */
    public String addFuel(Long carId, double liters, BigDecimal price, long odometer) throws IOException, InterruptedException {
        Map<String, Object> payload = new HashMap<>();
        payload.put("liters", liters);
        payload.put("price", price);
        payload.put("odometer", odometer);

        String json = objectMapper.writeValueAsString(payload);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/api/cars/" + carId + "/fuel"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        return checkStatus(response);
    }

    /**
     * Sends a request to get fuel statistics.
     *
     * @param carId ID of the car
     * @return the raw JSON response
     * @throws IOException if I/O error occurs
     * @throws InterruptedException if request is interrupted
     */
    public String getFuelStats(Long carId) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/api/cars/" + carId + "/fuel/stats"))
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        return checkStatus(response);
    }
    
    private String checkStatus(HttpResponse<String> response) throws IOException {
        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            return response.body();
        } else {
            throw new IOException("Request failed: " + response.statusCode() + " - " + response.body());
        }
    }
}
