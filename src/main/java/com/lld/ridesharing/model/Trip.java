package com.lld.ridesharing.model;

import com.lld.ridesharing.enums.DriverStatus;
import com.lld.ridesharing.enums.TripStatus;
import com.lld.ridesharing.fare.FareStrategy;
import java.util.UUID;

public class Trip {
    private final String tripId;
    private final Rider rider;
    private Driver driver;
    private final Location pickup;
    private final Location destination;
    private TripStatus status;
    private double fare;
    private final FareStrategy fareStrategy;

    public Trip(Rider rider, Location pickup, Location destination, FareStrategy fareStrategy) {
        this.tripId = "TRIP-" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
        this.rider=rider; this.pickup=pickup; this.destination=destination;
        this.fareStrategy=fareStrategy; this.status=TripStatus.REQUESTED;
    }

    public void assignDriver(Driver driver) {
        this.driver = driver;
        this.status = TripStatus.DRIVER_ASSIGNED;
        driver.setStatus(DriverStatus.ON_TRIP);
        System.out.println(driver.getName() + " assigned to " + rider.getName() + "'s trip");
    }

    public void start() {
        this.status = TripStatus.IN_PROGRESS;
        System.out.println("Trip started: " + pickup + " -> " + destination);
    }

    public double complete() {
        this.status = TripStatus.COMPLETED;
        double distance = pickup.distanceTo(destination);
        double duration = 20.0; // simulated 20 minutes
        this.fare = fareStrategy.calculateFare(distance, duration);
        driver.setStatus(DriverStatus.AVAILABLE);
        driver.updateLocation(destination);
        System.out.printf("Trip completed | %.2f km | Fare(%s): Rs %.2f%n",
            distance, fareStrategy.getName(), fare);
        return fare;
    }

    public void cancel() {
        this.status = TripStatus.CANCELLED;
        if (driver != null) driver.setStatus(DriverStatus.AVAILABLE);
    }

    public String getTripId() { return tripId; }
    public TripStatus getStatus() { return status; }
    public double getFare() { return fare; }
}
