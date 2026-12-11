package com.example.TruckLoad_Booking.Controller;

import java.util.List;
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

import com.example.TruckLoad_Booking.DTO.BookingRequest;
import com.example.TruckLoad_Booking.Model.Booking;
import com.example.TruckLoad_Booking.Service.BookingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingService bookingsev;

    // 1. Create booking from quotation
    @PostMapping("/create")
    public String createBooking(@Valid @RequestBody BookingRequest request) {

        return bookingsev.createBooking(request);
    }

    // 2. Get booking by bookingId
    @GetMapping("/get/{id}")
    public Object getBooking(@PathVariable Integer id) {

        Optional<Booking> booking = bookingsev.getBookingById(id);

        if (booking.isPresent()) {
            return booking.get();
        }
        else {
            return "Booking Not Found";
        }
    }

    // 3. Get all bookings for a Client
    @GetMapping("/client/{clientId}")
    public List<Booking> getBookingsByClient(@PathVariable Integer clientId) {

        return bookingsev.getBookingsByClient(clientId);
    }

    // 4. Update booking status
    @PutMapping("/status/{id}")
    public String updateBookingStatus(@PathVariable Integer id, @RequestParam String status) {

        return bookingsev.updateBookingStatus(id, status);
    }
}
