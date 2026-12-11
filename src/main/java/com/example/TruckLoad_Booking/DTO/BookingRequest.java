package com.example.TruckLoad_Booking.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BookingRequest {

    @NotNull(message = "Quotation ID is Required")
    private Integer quotationId;
}
