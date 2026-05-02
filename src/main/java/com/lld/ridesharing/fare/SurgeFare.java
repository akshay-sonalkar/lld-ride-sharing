package com.lld.ridesharing.fare;

public class SurgeFare implements FareStrategy {
    private final FareStrategy base;
    private final double surgeMultiplier;

    public SurgeFare(FareStrategy base, double surgeMultiplier) {
        this.base=base; this.surgeMultiplier=surgeMultiplier;
    }

    @Override public double calculateFare(double distanceKm, double durationMinutes) {
        return base.calculateFare(distanceKm, durationMinutes) * surgeMultiplier;
    }

    @Override public String getName() { return "Surge(x" + surgeMultiplier + ")"; }
}
