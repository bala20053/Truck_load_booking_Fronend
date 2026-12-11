package com.example.TruckLoad_Booking.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TruckLoad_Booking.Model.Load;
import com.example.TruckLoad_Booking.Model.Truck;
import com.example.TruckLoad_Booking.Repository.LoadRepository;
import com.example.TruckLoad_Booking.Repository.TruckRepository;

@Service
public class MatchingService {

    @Autowired
    private LoadRepository loadrepo;

    @Autowired
    private TruckRepository truckrepo;

    public Object findMatchingTrucksForLoad(Integer loadId) {

        Optional<Load> load = loadrepo.findById(loadId);

        if (load.isEmpty()) {
            return "Load Not Found";
        }

        Load l = load.get();
        List<Truck> availableTrucks = truckrepo.findByAvailableTrue();
        List<Truck> matchedTrucks = new ArrayList<>();

        for (Truck t : availableTrucks) {

            boolean capacityMatch = t.getCapacity() != null && l.getWeight() != null
                    && t.getCapacity() >= l.getWeight();

            boolean typeMatch = t.getTruckType() != null && l.getRequiredTruckType() != null
                    && t.getTruckType().equalsIgnoreCase(l.getRequiredTruckType());

            boolean locationMatch = t.getCurrentLocation() != null && l.getPickupLocation() != null
                    && t.getCurrentLocation().equalsIgnoreCase(l.getPickupLocation());

            if (capacityMatch && typeMatch && locationMatch) {
                matchedTrucks.add(t);
            }
        }

        return matchedTrucks;
    }

    public Object findMatchingLoadsForTruck(Integer truckId) {

        Optional<Truck> truck = truckrepo.findById(truckId);

        if (truck.isEmpty()) {
            return "Truck Not Found";
        }

        Truck t = truck.get();

        if (!t.isAvailable()) {
            return "Truck is Currently Not Available";
        }

        List<Load> openLoads = loadrepo.findByStatus("OPEN");
        List<Load> matchedLoads = new ArrayList<>();

        for (Load l : openLoads) {

            boolean capacityMatch = t.getCapacity() != null && l.getWeight() != null
                    && t.getCapacity() >= l.getWeight();

            boolean typeMatch = t.getTruckType() != null && l.getRequiredTruckType() != null
                    && t.getTruckType().equalsIgnoreCase(l.getRequiredTruckType());

            boolean locationMatch = t.getCurrentLocation() != null && l.getPickupLocation() != null
                    && t.getCurrentLocation().equalsIgnoreCase(l.getPickupLocation());

            if (capacityMatch && typeMatch && locationMatch) {
                matchedLoads.add(l);
            }
        }

        return matchedLoads;
    }
}
