package com.example.TruckLoad_Booking.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.TruckLoad_Booking.DTO.RegistrationRequest;
import com.example.TruckLoad_Booking.Service.RegistractionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping ("client")
public class RegistractionController {

    @Autowired
    private RegistractionService regiserv;
 
    @PostMapping("/register")
    public String registerclient(@Valid @RequestBody RegistrationRequest request) {
        return regiserv.registerClient(request);
    }
}
