package com.example.TruckLoad_Booking.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.TruckLoad_Booking.Model.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer> {

    List<Booking> findByClient_ClientId(Integer clientId);

    List<Booking> findByTruckOwner_OwnerId(Integer ownerId);

    boolean existsByQuotation_QuotationId(Integer quotationId);
}
