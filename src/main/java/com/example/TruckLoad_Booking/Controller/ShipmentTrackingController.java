package com.example.TruckLoad_Booking.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.TruckLoad_Booking.DTO.TrackingRequest;
import com.example.TruckLoad_Booking.DTO.TrackingUpdateRequest;
import com.example.TruckLoad_Booking.Model.ShipmentTracking;
import com.example.TruckLoad_Booking.Service.ShipmentTrackingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/tracking")
public class ShipmentTrackingController {

    @Autowired
    private ShipmentTrackingService trackingsev;

    @PostMapping("/create")
    public Object createTracking(@Valid @RequestBody TrackingRequest request) {

        return trackingsev.createTracking(request);
    }

    @GetMapping("/{bookingId}")
    public Object getTracking(@PathVariable Integer bookingId) {

        Optional<ShipmentTracking> tracking = trackingsev.getTrackingByBookingId(bookingId);

        if (tracking.isPresent()) {
            return tracking.get();
        }
        else {
            return "Shipment Tracking Not Found";
        }
    }

    @PutMapping("/update/{id}")
    public String updateTracking(
            @PathVariable Integer id,
            @Valid @RequestBody TrackingUpdateRequest request) {

        return trackingsev.updateTracking(id, request);
    }
}
