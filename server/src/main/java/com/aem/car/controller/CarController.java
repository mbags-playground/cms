package com.aem.car.controller;

import com.aem.car.model.Car;
import com.aem.car.service.CarService;
import com.aem.car.service.CarService.FuelStats;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/cars")
@Tag(name = "Car Management", description = "Endpoints for managing cars and fuel entries")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    /**
     * Registers a new car in the system.
     *
     * @param request the car creation request
     * @return the created Car entity
     */
    @Operation(summary = "Create a new car", description = "Registers a new car with brand, model, and year.")
    @PostMapping
    public Car createCar(@RequestBody CarRequest request) {
        return carService.createCar(request.brand(), request.model(), request.year());
    }

    /**
     * Lists all registered cars.
     *
     * @return list of cars
     */
    @Operation(summary = "List all cars", description = "Retrieves a list of all registered cars.")
    @GetMapping
    public List<Car> listCars() {
        return carService.getAllCars();
    }

    /**
     * Adds a fuel entry to a specific car.
     *
     * @param id the car ID
     * @param request the fuel entry details
     * @return the updated Car entity
     */
    @Operation(summary = "Add fuel entry", description = "Records a fuel transaction for a specific car.")
    @PostMapping("/{id}/fuel")
    public Car addFuel(@PathVariable("id") Long id, @RequestBody FuelRequest request) {
        try {
            System.out.println("Adding fuel to car: " + id);
            System.out.println("Request: " + request);
            return carService.addFuel(id, request.liters(), request.price(), request.odometer());
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    /**
     * Retrieves fuel statistics for a specific car.
     *
     * @param id the car ID
     * @return the calculated fuel statistics
     */
    @Operation(summary = "Get fuel statistics", description = "Calculates total fuel, cost, and average consumption for a car.")
    @GetMapping("/{id}/fuel/stats")
    public ResponseEntity<FuelStats> getStats(@PathVariable("id") Long id) {
        return carService.getCar(id)
                .map(car -> ResponseEntity.ok(carService.calculateStats(car)))
                .orElse(ResponseEntity.notFound().build());
    }

    // DTOs
    public record CarRequest(String brand, String model, int year) {}
    public record FuelRequest(double liters, BigDecimal price, long odometer) {}
}
