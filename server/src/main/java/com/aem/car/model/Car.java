package com.aem.car.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Domain entity representing a Car.
 * Contains basic details (id, brand, model, year) and a list of fuel entries.
 */
public class Car {
    /** Unique identifier for the car. */
    private Long id;
    
    /** Manufacturer brand (e.g., Toyota). */
    private String brand;
    
    /** Model name (e.g., Corolla). */
    private String model;
    
    /** Year of manufacture. */
    private int year;
    
    /** History of fuel entries for this car. */
    private List<FuelEntry> fuelEntries = new ArrayList<>();

    /**
     * Default constructor for serialization.
     */
    public Car() {}

    /**
     * Full constructor.
     * @param id unique ID
     * @param brand manufacturer
     * @param model model name
     * @param year manufacture year
     * @param fuelEntries list of fuel transactions
     */
    public Car(Long id, String brand, String model, int year, List<FuelEntry> fuelEntries) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.fuelEntries = fuelEntries;
    }

    /** @return the unique ID of the car */
    public Long getId() { return id; }
    /** @param id the unique ID to set */
    public void setId(Long id) { this.id = id; }

    /** @return the manufacturer brand */
    public String getBrand() { return brand; }
    /** @param brand the manufacturer brand to set */
    public void setBrand(String brand) { this.brand = brand; }

    /** @return car the model name */
    public String getModel() { return model; }
    /** @param model the model name to set */
    public void setModel(String model) { this.model = model; }

    /** @return the year of manufacture */
    public int getYear() { return year; }
    /** @param year the year to set */
    public void setYear(int year) { this.year = year; }

    /** @return list of recorded fuel entries */
    public List<FuelEntry> getFuelEntries() { return fuelEntries; }
    /** @param fuelEntries the list of fuel entries to set */
    public void setFuelEntries(List<FuelEntry> fuelEntries) { this.fuelEntries = fuelEntries; }
}
