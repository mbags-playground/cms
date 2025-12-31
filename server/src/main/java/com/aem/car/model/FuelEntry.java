package com.aem.car.model;

import java.math.BigDecimal;

/**
 * Value object representing a single fuel transaction.
 * Records the liters pumped, price paid, and odometer reading at the time.
 */
public class FuelEntry {
    /** Amount of fuel added in liters. */
    private double liters;
    
    /** Total price paid for the fuel. */
    private BigDecimal price;
    
    /** Odometer reading at the time of fueling. */
    private long odometer;

    /**
     * Default constructor for serialization.
     */
    public FuelEntry() {}

    /**
     * Full constructor.
     * @param liters fuel amount
     * @param price total cost
     * @param odometer vehicle mileage
     */
    public FuelEntry(double liters, BigDecimal price, long odometer) {
        this.liters = liters;
        this.price = price;
        this.odometer = odometer;
    }

    /** @return liters of fuel added */
    public double getLiters() { return liters; }
    /** @param liters amount in liters to set */
    public void setLiters(double liters) { this.liters = liters; }

    /** @return total price paid */
    public BigDecimal getPrice() { return price; }
    /** @param price the price to set */
    public void setPrice(BigDecimal price) { this.price = price; }

    /** @return odometer reading at fueling */
    public long getOdometer() { return odometer; }
    /** @param odometer the reading to set */
    public void setOdometer(long odometer) { this.odometer = odometer; }
}
