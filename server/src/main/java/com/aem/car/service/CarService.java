package com.aem.car.service;

import com.aem.car.model.Car;
import com.aem.car.model.FuelEntry;
import com.aem.car.repository.CarRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;

/**
 * Service class for managing Car entities.
 * Handles creation, retrieval, fuel addition, and statistics calculation.
 */
@Service
public class CarService {

    private final CarRepository carRepository;

    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    /**
     * Creates a new car registration.
     *
     * @param brand the car manufacturer
     * @param model the car model
     * @param year the manufacturing year
     * @return the persisted Car entity
     */
    public Car createCar(String brand, String model, int year) {
        Car car = new Car();
        car.setBrand(brand);
        car.setModel(model);
        car.setYear(year);
        return carRepository.save(car);
    }

    /**
     * Retrieves all registered cars.
     *
     * @return a list of all cars
     */
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    /**
     * Adds a fuel entry to a specific car.
     *
     * @param carId the ID of the car
     * @param liters amount of fuel in liters
     * @param price total price paid
     * @param odometer current odometer reading
     * @return the updated Car entity
     */
    public Car addFuel(Long carId, double liters, BigDecimal price, long odometer) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new IllegalArgumentException("Car not found with id: " + carId));
        
        FuelEntry entry = new FuelEntry(liters, price, odometer);
        car.getFuelEntries().add(entry);
        return carRepository.save(car);
    }

    public Optional<Car> getCar(Long carId) {
        return carRepository.findById(carId);
    }

    /**
     * Calculates fuel statistics for a given car.
     *
     * @param car the car to calculate stats for
     * @return a FuelStats record containing total fuel, cost, and average consumption
     */
    public FuelStats calculateStats(Car car) {
        List<FuelEntry> entries = car.getFuelEntries();
        if (entries.isEmpty()) {
            return new FuelStats(0, BigDecimal.ZERO, 0.0);
        }

        double totalFuel = entries.stream().mapToDouble(FuelEntry::getLiters).sum();
        BigDecimal totalCost = entries.stream()
                .map(FuelEntry::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        double avgConsumption = 0.0;
        if (entries.size() > 1) {
            long minOdo = entries.stream().mapToLong(FuelEntry::getOdometer).min().getAsLong();
            long maxOdo = entries.stream().mapToLong(FuelEntry::getOdometer).max().getAsLong();
            long distance = maxOdo - minOdo;
            
            double relevantFuel = 0;
            for (int i = 1; i < entries.size(); i++) {
                relevantFuel += entries.get(i).getLiters();
            }
            
            if (distance > 0) {
                 avgConsumption = (relevantFuel / distance) * 100;
            }
        }

        return new FuelStats(
            totalFuel, 
            totalCost, 
            BigDecimal.valueOf(avgConsumption).setScale(2, RoundingMode.HALF_UP).doubleValue()
        );
    }

    public record FuelStats(double totalFuel, BigDecimal totalCost, double averageConsumption) {}
}
