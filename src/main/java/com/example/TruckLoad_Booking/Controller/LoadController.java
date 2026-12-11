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

import com.example.TruckLoad_Booking.DTO.LoadRequest;
import com.example.TruckLoad_Booking.Model.Load;
import com.example.TruckLoad_Booking.Service.LoadService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/load")
public class LoadController {

    @Autowired
    private LoadService loadsev;

    // 1. Create a new load
    @PostMapping("/create")
    public String createLoad(@Valid @RequestBody LoadRequest request) {

        return loadsev.createLoad(request);
    }

    // 2. Get load by loadId
    @GetMapping("/get/{id}")
    public Object getLoad(@PathVariable Integer id) {

        Optional<Load> load = loadsev.getLoadById(id);

        if (load.isPresent()) {
            return load.get();
        }
        else {
            return "Load Not Found";
        }
    }

    // 3. Get all loads posted by a Client
    @GetMapping("/client/{clientId}")
    public List<Load> getLoadsByClient(@PathVariable Integer clientId) {

        return loadsev.getLoadsByClient(clientId);
    }

    // 4. Update load details
    @PutMapping("/update/{id}")
    public String updateLoad(@PathVariable Integer id, @RequestBody LoadRequest request) {

        return loadsev.updateLoad(id, request);
    }

    // 5. Delete load by loadId
    @DeleteMapping("/delete/{id}")
    public String deleteLoad(@PathVariable Integer id) {

        return loadsev.deleteLoad(id);
    }
}
