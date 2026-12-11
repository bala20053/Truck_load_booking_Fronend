package com.example.TruckLoad_Booking.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.TruckLoad_Booking.DTO.ForgotPasswordRequest;
import com.example.TruckLoad_Booking.DTO.ResetPasswordRequest;
import com.example.TruckLoad_Booking.DTO.TruckOwnerRegistrationRequest;
import com.example.TruckLoad_Booking.Service.AccountAuthService;

import jakarta.validation.Valid;

@RestController
public class AccountAuthController {

    @Autowired
    private AccountAuthService accountauthsev;

    @PostMapping("/truckowner/register")
    public String registerTruckOwner(@Valid @RequestBody TruckOwnerRegistrationRequest request) {
        return accountauthsev.registerTruckOwner(request);
    }

    @PostMapping("/auth/forgot-password")
    public String forgotPassword(@Valid @RequestBody ForgotPasswordRequest request) {
        return accountauthsev.forgotPassword(request);
    }

    @PostMapping("/auth/reset-password")
    public String resetPassword(@Valid @RequestBody ResetPasswordRequest request) {
        return accountauthsev.resetPassword(request);
    }
}
