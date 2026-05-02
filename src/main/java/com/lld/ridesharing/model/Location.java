package com.lld.ridesharing.model;

public class Location {
    private final double lat;
    private final double lng;
    private final String name;

    public Location(double lat, double lng, String name) {
        this.lat=lat; this.lng=lng; this.name=name;
    }

    public double distanceTo(Location other) {
        double dlat = this.lat - other.lat;
        double dlng = this.lng - other.lng;
        return Math.sqrt(dlat*dlat + dlng*dlng) * 111.0; // approx km
    }

    public double getLat() { return lat; }
    public double getLng() { return lng; }
    public String getName() { return name; }

    @Override public String toString() { return name; }
}
