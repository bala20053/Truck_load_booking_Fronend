package com.example.TruckLoad_Booking.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TruckLoad_Booking.DTO.TruckRequest;
import com.example.TruckLoad_Booking.Model.Truck;
import com.example.TruckLoad_Booking.Model.TruckOwner;
import com.example.TruckLoad_Booking.Repository.TruckOwnerRepository;
import com.example.TruckLoad_Booking.Repository.TruckRepository;

@Service
public class TruckService {

    @Autowired
    private TruckRepository truckrepo;

    @Autowired
    private TruckOwnerRepository truckownerrepo;

    public String addTruck(TruckRequest request) {

        Optional<TruckOwner> owner = truckownerrepo.findById(request.getOwnerId());

        if (owner.isEmpty()) {
            return "Truck Owner Not Found";
        }

        if (truckrepo.existsByTruckNumber(request.getTruckNumber())) {
            return "Truck Number Already Exists";
        }

        Truck t = new Truck();
        t.setTruckNumber(request.getTruckNumber());
        t.setTruckType(request.getTruckType());
        t.setCapacity(request.getCapacity());
        t.setCurrentLocation(request.getCurrentLocation());

        if (request.getAvailable() != null) {
            t.setAvailable(request.getAvailable());
        }
        else {
            t.setAvailable(true);
        }

        t.setVerified(false);
        t.setTruckOwner(owner.get());

        truckrepo.save(t);

        return "Truck Added Successfully";
    }

    public Optional<Truck> getTruckById(Integer id) {

        return truckrepo.findById(id);
    }

    public List<Truck> getTrucksByOwner(Integer ownerId) {

        return truckrepo.findByTruckOwner_OwnerId(ownerId);
    }

    public String updateTruck(Integer id, TruckRequest request) {

        Optional<Truck> truck = truckrepo.findById(id);

        if (truck.isPresent()) {

            Truck t = truck.get();

            if (request.getTruckNumber() != null && !request.getTruckNumber().equals(t.getTruckNumber())) {
                if (truckrepo.existsByTruckNumber(request.getTruckNumber())) {
                    return "Truck Number Already Exists";
                }
                t.setTruckNumber(request.getTruckNumber());
            }

            if (request.getTruckType() != null) {
                t.setTruckType(request.getTruckType());
            }

            if (request.getCapacity() != null) {
                t.setCapacity(request.getCapacity());
            }

            if (request.getCurrentLocation() != null) {
                t.setCurrentLocation(request.getCurrentLocation());
            }

            if (request.getAvailable() != null) {
                t.setAvailable(request.getAvailable());
            }

            truckrepo.save(t);

            return "Truck Updated Successfully";
        }
        else {

            return "Truck Not Found";
        }
    }

    public String deleteTruck(Integer id) {

        Optional<Truck> truck = truckrepo.findById(id);

        if (truck.isPresent()) {

            truckrepo.delete(truck.get());

            return "Truck Deleted Successfully";
        }
        else {

            return "Truck Not Found";
        }
    }
}
