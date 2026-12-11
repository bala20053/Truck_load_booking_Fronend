package com.example.TruckLoad_Booking.DTO;

import lombok.Data;

@Data
public class LoginResponse {

    private String message;

    private String email;

    private String role;

    private Integer userId;

    private Integer profileId;

    private String name;

    private String phone;

    private String companyName;

    private String address;
}
