package com.example.TruckLoad_Booking.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TrackingRequest {

    @NotNull(message = "Booking ID is Required")
    private Integer bookingId;

    @NotBlank(message = "Current Location is Required")
    private String currentLocation;
}
