package com.example.TruckLoad_Booking.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class PaymentRequest {

    @NotNull(message = "Booking ID is Required")
    private Integer bookingId;

    @NotNull(message = "Amount is Required")
    @Positive(message = "Amount must be greater than zero")
    private Double amount;

    @NotBlank(message = "Payment Method is Required")
    private String paymentMethod;

    private String transactionId;
}
