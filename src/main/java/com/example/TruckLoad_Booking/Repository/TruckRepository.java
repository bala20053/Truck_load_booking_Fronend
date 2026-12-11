package com.example.TruckLoad_Booking.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.TruckLoad_Booking.Model.Truck;

public interface TruckRepository extends JpaRepository<Truck, Integer> {

    boolean existsByTruckNumber(String truckNumber);

    List<Truck> findByTruckOwner_OwnerId(Integer ownerId);

    List<Truck> findByAvailableTrue();
}
