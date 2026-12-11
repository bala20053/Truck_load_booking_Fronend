package com.example.TruckLoad_Booking.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TruckOwnerRegistrationRequest {

    @NotBlank(message = "Name is Required")
    private String name;

    @NotBlank(message = "Email is Required")
    @Email(message = "Enter Valid Email")
    private String email;

    @NotBlank(message = "Password is Required")
    @Size(min = 8, message = "Minimum 8 Characters Required")
    private String password;

    @NotBlank(message = "Phone is Required")
    private String phone;

    private String companyName;

    private String address;

    @NotBlank(message = "License Number is Required")
    private String licenseNumber;
}
