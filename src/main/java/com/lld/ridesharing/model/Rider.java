package com.lld.ridesharing.model;

public class Rider {
    private final String riderId;
    private final String name;
    private final String phone;

    public Rider(String riderId, String name, String phone) {
        this.riderId=riderId; this.name=name; this.phone=phone;
    }

    public String getRiderId() { return riderId; }
    public String getName() { return name; }

    @Override public String toString() { return "Rider[" + riderId + "] " + name; }
}
