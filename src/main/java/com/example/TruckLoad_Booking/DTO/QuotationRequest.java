package com.example.TruckLoad_Booking.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class QuotationRequest {

    @NotNull(message = "Load ID is Required")
    private Integer loadId;

    @NotNull(message = "Truck ID is Required")
    private Integer truckId;

    @NotNull(message = "Owner ID is Required")
    private Integer ownerId;

    @NotNull(message = "Price is Required")
    @Positive(message = "Price must be greater than zero")
    private Double price;

    private String notes;
}
