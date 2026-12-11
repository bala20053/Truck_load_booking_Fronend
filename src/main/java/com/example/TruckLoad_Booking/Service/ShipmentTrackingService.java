package com.example.TruckLoad_Booking.Service;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TruckLoad_Booking.DTO.TrackingRequest;
import com.example.TruckLoad_Booking.DTO.TrackingUpdateRequest;
import com.example.TruckLoad_Booking.Model.Booking;
import com.example.TruckLoad_Booking.Model.ShipmentTracking;
import com.example.TruckLoad_Booking.Repository.BookingRepository;
import com.example.TruckLoad_Booking.Repository.ShipmentTrackingRepository;

@Service
public class ShipmentTrackingService {

    @Autowired
    private ShipmentTrackingRepository trackingrepo;

    @Autowired
    private BookingRepository bookingrepo;

    public Object createTracking(TrackingRequest request) {

        Optional<Booking> booking = bookingrepo.findById(request.getBookingId());

        if (booking.isEmpty()) {
            return "Booking Not Found";
        }

        // A booking can have only one tracking record.
        if (trackingrepo.existsByBooking_BookingId(request.getBookingId())) {
            return "Shipment Tracking Already Exists for This Booking";
        }

        ShipmentTracking tracking = new ShipmentTracking();
        tracking.setBooking(booking.get());
        tracking.setCurrentLocation(request.getCurrentLocation());
        tracking.setDeliveryStatus("PENDING");
        tracking.setLastUpdated(LocalDate.now().toString());

        return trackingrepo.save(tracking);
    }

    public Optional<ShipmentTracking> getTrackingByBookingId(Integer bookingId) {

        return trackingrepo.findByBooking_BookingId(bookingId);
    }

    public String updateTracking(Integer id, TrackingUpdateRequest request) {

        Optional<ShipmentTracking> tracking = trackingrepo.findById(id);

        if (tracking.isEmpty()) {
            return "Shipment Tracking Not Found";
        }

        String normalizedStatus = request.getDeliveryStatus().trim().toUpperCase();

        if (!normalizedStatus.equals("PENDING")
                && !normalizedStatus.equals("IN_TRANSIT")
                && !normalizedStatus.equals("DELIVERED")
                && !normalizedStatus.equals("DELAYED")) {
            return "Invalid Delivery Status. Use PENDING, IN_TRANSIT, DELIVERED, or DELAYED";
        }

        ShipmentTracking shipment = tracking.get();
        shipment.setCurrentLocation(request.getCurrentLocation());
        shipment.setDeliveryStatus(normalizedStatus);
        shipment.setLastUpdated(LocalDate.now().toString());
        trackingrepo.save(shipment);

        return "Shipment Tracking Updated Successfully";
    }
}
