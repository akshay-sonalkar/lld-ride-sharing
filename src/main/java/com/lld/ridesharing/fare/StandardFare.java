package com.lld.ridesharing.fare;

public class StandardFare implements FareStrategy {
    private final double baseFare;
    private final double perKm;
    private final double perMinute;

    public StandardFare(double baseFare, double perKm, double perMinute) {
        this.baseFare=baseFare; this.perKm=perKm; this.perMinute=perMinute;
    }

    @Override public double calculateFare(double distanceKm, double durationMinutes) {
        return baseFare + (perKm * distanceKm) + (perMinute * durationMinutes);
    }

    @Override public String getName() { return "Standard"; }
}
