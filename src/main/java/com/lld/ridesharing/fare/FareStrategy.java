package com.lld.ridesharing.fare;

public interface FareStrategy {
    double calculateFare(double distanceKm, double durationMinutes);
    String getName();
}
