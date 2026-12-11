package com.example.TruckLoad_Booking.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.TruckLoad_Booking.Service.MatchingService;

@RestController
@RequestMapping("/match")
public class MatchingController {

    @Autowired
    private MatchingService matchingsev;

    // 1. Find matching available trucks for a Load
    @GetMapping("/trucks/{loadId}")
    public Object findMatchingTrucks(@PathVariable Integer loadId) {

        return matchingsev.findMatchingTrucksForLoad(loadId);
    }

    // 2. Find matching open loads for a Truck
    @GetMapping("/loads/{truckId}")
    public Object findMatchingLoads(@PathVariable Integer truckId) {

        return matchingsev.findMatchingLoadsForTruck(truckId);
    }
}
