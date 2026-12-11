package com.example.TruckLoad_Booking.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class TruckRequest {

    @NotNull(message = "Owner ID is Required")
    private Integer ownerId;

    @NotBlank(message = "Truck Number is Required")
    private String truckNumber;

    @NotBlank(message = "Truck Type is Required")
    private String truckType;

    @NotNull(message = "Capacity is Required")
    @Positive(message = "Capacity must be greater than zero")
    private Double capacity;

    @NotBlank(message = "Current Location is Required")
    private String currentLocation;

    private Boolean available;
}
