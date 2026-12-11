package com.example.TruckLoad_Booking.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class LoadRequest {

    @NotNull(message = "Client ID is Required")
    private Integer clientId;

    @NotBlank(message = "Pickup Location is Required")
    private String pickupLocation;

    @NotBlank(message = "Drop Location is Required")
    private String dropLocation;

    @NotBlank(message = "Material Type is Required")
    private String materialType;

    @NotNull(message = "Weight is Required")
    @Positive(message = "Weight must be greater than zero")
    private Double weight;

    @NotBlank(message = "Required Truck Type is Required")
    private String requiredTruckType;

    @NotBlank(message = "Pickup Date is Required")
    private String pickupDate;

    private String status;
}
