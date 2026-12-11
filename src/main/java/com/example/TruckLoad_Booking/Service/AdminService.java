package com.example.TruckLoad_Booking.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.TruckLoad_Booking.DTO.AdminRegistrationRequest;
import com.example.TruckLoad_Booking.Model.Booking;
import com.example.TruckLoad_Booking.Model.Client;
import com.example.TruckLoad_Booking.Model.TruckOwner;
import com.example.TruckLoad_Booking.Model.User;
import com.example.TruckLoad_Booking.Repository.BookingRepository;
import com.example.TruckLoad_Booking.Repository.ClientRepository;
import com.example.TruckLoad_Booking.Repository.TruckOwnerRepository;
import com.example.TruckLoad_Booking.Repository.UserRepository;

@Service
public class AdminService {

    @Autowired
    private ClientRepository clientrepo;

    @Autowired
    private TruckOwnerRepository truckownerrepo;

    @Autowired
    private BookingRepository bookingrepo;

    @Autowired
    private UserRepository userrepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void registerAdmin(AdminRegistrationRequest request) {
        if (request.getName() == null || request.getName().isBlank()) {
            throw new IllegalArgumentException("Admin name is required.");
        }

        if (request.getEmail() == null || request.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email is required.");
        }

        if (request.getPassword() == null || request.getPassword().length() < 8) {
            throw new IllegalArgumentException("Password must contain at least 8 characters.");
        }

        if (request.getConfirmPassword() == null
                || !request.getPassword().equals(request.getConfirmPassword())) {
            throw new IllegalArgumentException("Password and confirm password do not match.");
        }

        String email = request.getEmail().trim();
        if (userrepo.existsByEmail(email)) {
            throw new IllegalStateException("An account with this email already exists.");
        }

        User admin = new User();
        admin.setName(request.getName().trim());
        admin.setEmail(email);
        admin.setPassword(passwordEncoder.encode(request.getPassword()));
        admin.setRole("ADMIN");
        userrepo.save(admin);
    }

    public List<Client> getAllClients() {

        return clientrepo.findAll();
    }

    public List<TruckOwner> getAllTruckOwners() {

        return truckownerrepo.findAll();
    }

    public List<Booking> getAllBookings() {

        return bookingrepo.findAll();
    }
}
