package com.example.TruckLoad_Booking.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.TruckLoad_Booking.DTO.TruckRequest;
import com.example.TruckLoad_Booking.Model.Truck;
import com.example.TruckLoad_Booking.Service.TruckService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/truck")
public class TruckController {

    @Autowired
    private TruckService trucksev;

    // 1. Add a new truck
    @PostMapping("/add")
    public String addTruck(@Valid @RequestBody TruckRequest request) {

        return trucksev.addTruck(request);
    }

    // 2. Get truck by truckId
    @GetMapping("/get/{id}")
    public Object getTruck(@PathVariable Integer id) {

        Optional<Truck> truck = trucksev.getTruckById(id);

        if (truck.isPresent()) {
            return truck.get();
        }
        else {
            return "Truck Not Found";
        }
    }

    // 3. Get all trucks for a specific Truck Owner
    @GetMapping("/owner/{ownerId}")
    public List<Truck> getTrucksByOwner(@PathVariable Integer ownerId) {

        return trucksev.getTrucksByOwner(ownerId);
    }

    // 4. Update truck details
    @PutMapping("/update/{id}")
    public String updateTruck(@PathVariable Integer id, @RequestBody TruckRequest request) {

        return trucksev.updateTruck(id, request);
    }

    // 5. Delete truck by truckId
    @DeleteMapping("/delete/{id}")
    public String deleteTruck(@PathVariable Integer id) {

        return trucksev.deleteTruck(id);
    }
}
