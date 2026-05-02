package com.lld.ridesharing;

import com.lld.ridesharing.enums.DriverStatus;
import com.lld.ridesharing.enums.VehicleCategory;
import com.lld.ridesharing.fare.*;
import com.lld.ridesharing.model.*;
import java.util.*;

public class RideService {
    private final Map<String, Driver> drivers = new HashMap<>();
    private final Map<String, Rider>  riders  = new HashMap<>();
    private final Map<String, Trip>   trips   = new HashMap<>();
    private boolean isSurge = false;

    public void registerDriver(Driver d) { drivers.put(d.getDriverId(), d); }
    public void registerRider(Rider r)   { riders.put(r.getRiderId(), r); }
    public void setSurge(boolean surge)  { this.isSurge = surge; }

    public Trip requestRide(String riderId, Location pickup, Location dest, VehicleCategory category) {
        Rider rider = riders.get(riderId);
        if (rider == null) throw new IllegalArgumentException("Rider not found: " + riderId);

        Driver nearest = drivers.values().stream()
            .filter(d -> d.getStatus()==DriverStatus.AVAILABLE
                && d.getVehicle().getCategory()==category)
            .min(Comparator.comparingDouble(d -> d.getCurrentLocation().distanceTo(pickup)))
            .orElseThrow(() -> new RuntimeException("No available " + category + " driver nearby"));

        FareStrategy fs = buildFareStrategy(category);
        Trip trip = new Trip(rider, pickup, dest, fs);
        trip.assignDriver(nearest);
        trip.start();
        trips.put(trip.getTripId(), trip);
        return trip;
    }

    public double completeTrip(String tripId) {
        Trip trip = trips.get(tripId);
        if (trip == null) throw new IllegalArgumentException("Trip not found: " + tripId);
        return trip.complete();
    }

    private FareStrategy buildFareStrategy(VehicleCategory cat) {
        FareStrategy base = switch (cat) {
            case AUTO    -> new StandardFare(20,  8, 1.0);
            case MINI    -> new StandardFare(30, 10, 1.5);
            case SEDAN   -> new StandardFare(50, 14, 2.0);
            case SUV     -> new StandardFare(80, 18, 2.5);
            case PREMIUM -> new StandardFare(120,25, 3.0);
        };
        return isSurge ? new SurgeFare(base, 1.5) : base;
    }
}
