package com.lld.ridesharing;

import com.lld.ridesharing.enums.VehicleCategory;
import com.lld.ridesharing.model.*;

public class Main {
    public static void main(String[] args) {
        RideService service = new RideService();

        Location dadar      = new Location(19.0178, 72.8478, "Dadar");
        Location bandra     = new Location(19.0544, 72.8402, "Bandra");
        Location andheri    = new Location(19.1136, 72.8697, "Andheri");
        Location churchgate = new Location(18.9322, 72.8264, "Churchgate");

        service.registerDriver(new Driver("D1", "Ramesh", new Vehicle("MH01AB1234", "Maruti Alto",  VehicleCategory.MINI),  dadar));
        service.registerDriver(new Driver("D2", "Suresh", new Vehicle("MH01CD5678", "Honda City",   VehicleCategory.SEDAN), bandra));
        service.registerDriver(new Driver("D3", "Mahesh", new Vehicle("MH01EF9012", "Bajaj Auto",   VehicleCategory.AUTO),  andheri));

        service.registerRider(new Rider("R1", "Akshay", "9876543210"));
        service.registerRider(new Rider("R2", "Priya",  "9876543211"));

        System.out.println("=== Normal Pricing ===");
        Trip t1 = service.requestRide("R1", dadar, andheri, VehicleCategory.MINI);
        service.completeTrip(t1.getTripId());

        System.out.println("\n=== Surge Pricing (1.5x) ===");
        service.setSurge(true);
        Trip t2 = service.requestRide("R2", bandra, churchgate, VehicleCategory.SEDAN);
        service.completeTrip(t2.getTripId());
    }
}
