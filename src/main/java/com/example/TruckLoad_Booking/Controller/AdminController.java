package com.example.TruckLoad_Booking.Controller;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.TruckLoad_Booking.DTO.AdminRegistrationRequest;
import com.example.TruckLoad_Booking.Model.Booking;
import com.example.TruckLoad_Booking.Model.Client;
import com.example.TruckLoad_Booking.Model.TruckOwner;
import com.example.TruckLoad_Booking.Service.AdminService;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminsev;

    @PostMapping("/register")
    public ResponseEntity<String> registerAdmin(@Valid @RequestBody AdminRegistrationRequest request) {
        try {
            adminsev.registerAdmin(request);
            return ResponseEntity.status(HttpStatus.CREATED).body("Admin account created successfully.");
        } catch (IllegalStateException exception) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(exception.getMessage());
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.badRequest().body(exception.getMessage());
        }
    }

    @GetMapping("/clients")
    public List<Client> getAllClients() {

        return adminsev.getAllClients();
    }

    @GetMapping("/truckowners")
    public List<TruckOwner> getAllTruckOwners() {

        return adminsev.getAllTruckOwners();
    }

    @GetMapping("/bookings")
    public List<Booking> getAllBookings() {

        return adminsev.getAllBookings();
    }
}
