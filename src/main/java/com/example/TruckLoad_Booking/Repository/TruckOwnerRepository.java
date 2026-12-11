package com.example.TruckLoad_Booking.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.TruckLoad_Booking.Model.TruckOwner;

public interface TruckOwnerRepository extends JpaRepository<TruckOwner, Integer> {

    Optional<TruckOwner> findByUser_UserId(Integer userId);

}
