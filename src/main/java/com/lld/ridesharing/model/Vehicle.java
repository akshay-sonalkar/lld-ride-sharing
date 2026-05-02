package com.lld.ridesharing.model;

import com.lld.ridesharing.enums.VehicleCategory;

public class Vehicle {
    private final String plate;
    private final String model;
    private final VehicleCategory category;

    public Vehicle(String plate, String model, VehicleCategory category) {
        this.plate=plate; this.model=model; this.category=category;
    }

    public String getPlate() { return plate; }
    public VehicleCategory getCategory() { return category; }

    @Override public String toString() { return model + "[" + plate + "](" + category + ")"; }
}
