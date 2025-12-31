package com.aem.client;

import com.aem.client.api.CarClient;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.math.BigDecimal;
import java.util.concurrent.Callable;

/**
 * Main entry point for the Car Management CLI.
 * Uses Picocli for command parsing.
 */
@Command(name = "car-cli", mixinStandardHelpOptions = true, version = "1.0",
        description = "Car Management System CLI",
        subcommands = {
            CliApp.CreateCar.class,
            CliApp.AddFuel.class,
            CliApp.FuelStats.class
        })
public class CliApp implements Callable<Integer> {

    /** Default API URL. */
    private static final String DEFAULT_BASE_URL = "http://localhost:8080";
    
    /** Shared API client instance. */
    private static final CarClient client = new CarClient(DEFAULT_BASE_URL);
    
    /** Shared JSON mapper. */
    private static final ObjectMapper jsonMapper = new ObjectMapper();

    public static void main(String[] args) {
        int exitCode = new CommandLine(new CliApp()).execute(args);
        System.exit(exitCode);
    }

    @Override
    public Integer call() throws Exception {
        System.out.println("Welcome to Car Management CLI! Use --help to see commands.");
        return 0;
    }

    /**
     * Subcommand to register a new car.
     */
    @Command(name = "create-car", description = "Register a new car")
    static class CreateCar implements Callable<Integer> {
        @Option(names = {"--brand"}, required = true) String brand;
        @Option(names = {"--model"}, required = true) String model;
        @Option(names = {"--year"}, required = true) int year;

        @Override
        public Integer call() throws Exception {
            try {
                String response = client.createCar(brand, model, year);
                JsonNode node = jsonMapper.readTree(response);
                System.out.printf("Car Created! ID: %s, %s %s (%d)%n", 
                    node.get("id").asText(), brand, model, year);
                return 0;
            } catch (Exception e) {
                System.err.println("Error creating car: " + e.getMessage());
                return 1;
            }
        }
    }

    /**
     * Subcommand to add a fuel entry.
     */
    @Command(name = "add-fuel", description = "Add a fuel entry")
    static class AddFuel implements Callable<Integer> {
        @Option(names = {"--carId"}, required = true) Long carId;
        @Option(names = {"--liters"}, required = true) double liters;
        @Option(names = {"--price"}, required = true) BigDecimal price;
        @Option(names = {"--odometer"}, required = true) long odometer;

        @Override
        public Integer call() throws Exception {
            try {
                client.addFuel(carId, liters, price, odometer);
                System.out.println("Fuel entry added successfully!");
                return 0;
            } catch (Exception e) {
                System.err.println("Error adding fuel: " + e.getMessage());
                return 1;
            }
        }
    }

    /**
     * Subcommand to retrieve fuel statistics.
     */
    @Command(name = "fuel-stats", description = "Get fuel statistics for a car")
    static class FuelStats implements Callable<Integer> {
        @Option(names = {"--carId"}, required = true) Long carId;

        @Override
        public Integer call() throws Exception {
            try {
                String response = client.getFuelStats(carId);
                JsonNode node = jsonMapper.readTree(response);
                
                System.out.println("--- Fuel Statistics ---");
                System.out.printf("Total Fuel: %.2f L%n", node.get("totalFuel").asDouble());
                System.out.printf("Total Cost: %.2f%n", node.get("totalCost").asDouble());
                System.out.printf("Average Consumption: %.2f L/100km%n", node.get("averageConsumption").asDouble());
                return 0;
            } catch (Exception e) {
                System.err.println("Error fetching stats: " + e.getMessage());
                return 1;
            }
        }
    }
}
