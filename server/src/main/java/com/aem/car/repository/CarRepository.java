package com.aem.car.repository;

import com.aem.car.model.Car;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class CarRepository {
    /**
     * Internal storage for Car entities, keyed by ID.
     */
    private final Map<Long, Car> carStorage = new ConcurrentHashMap<>();
    
    /**
     * Atomic counter for generating unique Car IDs.
     */
    private final AtomicLong idGenerator = new AtomicLong(1);

    /**
     * Saves a car entity.
     * Generates a new ID if one is not present.
     *
     * @param car the entity to save
     * @return the saved entity with populated ID
     */
    public Car save(Car car) {
        if (car.getId() == null) {
            car.setId(idGenerator.getAndIncrement());
        }
        carStorage.put(car.getId(), car);
        return car;
    }

    /**
     * Retrieves all cars in the repository.
     *
     * @return a list of all cars
     */
    public List<Car> findAll() {
        return List.copyOf(carStorage.values());
    }

    /**
     * Finds a car by its unique ID.
     *
     * @param id the ID to search for
     * @return an Optional containing the car if found, or empty
     */
    public Optional<Car> findById(Long id) {
        return Optional.ofNullable(carStorage.get(id));
    }
}
