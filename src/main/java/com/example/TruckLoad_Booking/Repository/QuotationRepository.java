package com.example.TruckLoad_Booking.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.TruckLoad_Booking.Model.Quotation;

public interface QuotationRepository extends JpaRepository<Quotation, Integer> {

    List<Quotation> findByLoad_LoadId(Integer loadId);

    List<Quotation> findByTruckOwner_OwnerId(Integer ownerId);
}
