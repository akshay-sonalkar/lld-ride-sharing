package com.lld.ridesharing.model;

import com.lld.ridesharing.enums.DriverStatus;

public class Driver {
    private final String driverId;
    private final String name;
    private final Vehicle vehicle;
    private Location currentLocation;
    private DriverStatus status;
    private double rating;
    private int totalRatings;

    public Driver(String driverId, String name, Vehicle vehicle, Location location) {
        this.driverId=driverId; this.name=name; this.vehicle=vehicle;
        this.currentLocation=location; this.status=DriverStatus.AVAILABLE;
        this.rating=5.0; this.totalRatings=1;
    }

    public void addRating(double r) {
        rating = (rating * totalRatings + r) / (++totalRatings);
    }

    public void updateLocation(Location loc) { this.currentLocation = loc; }

    public String getDriverId() { return driverId; }
    public String getName() { return name; }
    public Vehicle getVehicle() { return vehicle; }
    public Location getCurrentLocation() { return currentLocation; }
    public DriverStatus getStatus() { return status; }
    public void setStatus(DriverStatus s) { this.status = s; }
    public double getRating() { return rating; }

    @Override public String toString() {
        return "Driver[" + driverId + "] " + name + " " + vehicle + " rating:" + String.format("%.1f", rating);
    }
}
