package com.example.TruckLoad_Booking.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.TruckLoad_Booking.Model.TruckOwner;
import com.example.TruckLoad_Booking.Service.TruckOwnerService;

@RestController
@RequestMapping("/truckowner")
public class TruckOwnerController {

    @Autowired
    private TruckOwnerService truckownersev;

    // Get Truck Owner by ownerId
    @GetMapping("/get/{id}")
    public Object getTruckOwner(@PathVariable Integer id) {

        Optional<TruckOwner> owner = truckownersev.getTruckOwnerById(id);

        if (owner.isPresent()) {
            return owner.get();
        }
        else {
            return "Truck Owner Not Found";
        }
    }

    // Get Truck Owner profile by userId
    @GetMapping("/profile")
    public Object getProfile(@RequestParam Integer id) {

        Optional<TruckOwner> owner = truckownersev.getProfile(id);

        if (owner.isPresent()) {
            return owner.get();
        }
        else {
            return "Truck Owner Profile Not Found";
        }
    }

    // Update Truck Owner details
    @PutMapping("/update/{id}")
    public String updateTruckOwner(@PathVariable Integer id, @RequestBody TruckOwner owner) {

        return truckownersev.updateTruckOwner(id, owner);
    }

    // Delete Truck Owner by ownerId
    @DeleteMapping("/delete/{id}")
    public String deleteTruckOwner(@PathVariable Integer id) {

        return truckownersev.deleteTruckOwner(id);
    }
}
