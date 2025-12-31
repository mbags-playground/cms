package com.aem.car.service;

import com.aem.car.model.Car;
import com.aem.car.repository.CarRepository;
import com.aem.car.service.CarService.FuelStats;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;


import static org.junit.jupiter.api.Assertions.*;

class CarServiceTest {

    private CarRepository carRepository;
    private CarService carService;

    @BeforeEach
    void setUp() {
        carRepository = new CarRepository(); // Manual instantiation
        carService = new CarService(carRepository);
    }

    @Test
    void testCreateCar() {
        Car car = carService.createCar("Toyota", "Corolla", 2020);
        assertNotNull(car.getId());
        assertEquals("Toyota", car.getBrand());
        assertEquals("Corolla", car.getModel());
    }

    @Test
    void testAddFuel() {
        Car car = carService.createCar("Honda", "Civic", 2019);
        carService.addFuel(car.getId(), 40.0, new BigDecimal("50.00"), 10000);

        Car retrieved = carService.getCar(car.getId()).orElseThrow();
        assertEquals(1, retrieved.getFuelEntries().size());
        assertEquals(40.0, retrieved.getFuelEntries().get(0).getLiters());
    }

    @Test
    void testCalculateStats_SingleEntry() {
        Car car = new Car();
        car.setId(1L);
        carService.calculateStats(car); 
        
        Car mockCar = new Car();
        FuelStats stats = carService.calculateStats(mockCar);
        assertEquals(0.0, stats.totalFuel());
        assertEquals(BigDecimal.ZERO, stats.totalCost());
    }

    @Test
    void testCalculateStats_MultipleEntries() {
        Car car = new Car();
        car.setId(1L);
        
        car.getFuelEntries().add(new com.aem.car.model.FuelEntry(10.0, new BigDecimal("20.00"), 10000));
        car.getFuelEntries().add(new com.aem.car.model.FuelEntry(8.0, new BigDecimal("16.00"), 10100));

        FuelStats stats = carService.calculateStats(car);

        assertEquals(18.0, stats.totalFuel());
        assertEquals(new BigDecimal("36.00"), stats.totalCost());
        assertEquals(8.0, stats.averageConsumption());
    }
}
