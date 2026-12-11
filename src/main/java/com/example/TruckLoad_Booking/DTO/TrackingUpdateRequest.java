package com.example.TruckLoad_Booking.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TrackingUpdateRequest {

    @NotBlank(message = "Current Location is Required")
    private String currentLocation;

    @NotBlank(message = "Delivery Status is Required")
    private String deliveryStatus;
}
