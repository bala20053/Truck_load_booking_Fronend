package com.example.TruckLoad_Booking.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.TruckLoad_Booking.Model.ShipmentTracking;

public interface ShipmentTrackingRepository extends JpaRepository<ShipmentTracking, Integer> {

    Optional<ShipmentTracking> findByBooking_BookingId(Integer bookingId);

    boolean existsByBooking_BookingId(Integer bookingId);
}
