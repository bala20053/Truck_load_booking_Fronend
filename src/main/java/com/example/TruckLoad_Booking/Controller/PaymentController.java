package com.example.TruckLoad_Booking.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.TruckLoad_Booking.DTO.PaymentRequest;
import com.example.TruckLoad_Booking.Model.Payment;
import com.example.TruckLoad_Booking.Service.PaymentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentsev;

    @PostMapping
    public Object createPayment(@Valid @RequestBody PaymentRequest request) {

        return paymentsev.createPayment(request);
    }

    @GetMapping("/{id}")
    public Object getPayment(@PathVariable Integer id) {

        Optional<Payment> payment = paymentsev.getPaymentById(id);

        if (payment.isPresent()) {
            return payment.get();
        }
        else {
            return "Payment Not Found";
        }
    }

    @PutMapping("/{id}/status")
    public String updatePaymentStatus(@PathVariable Integer id, @RequestParam String status) {

        return paymentsev.updatePaymentStatus(id, status);
    }
}
