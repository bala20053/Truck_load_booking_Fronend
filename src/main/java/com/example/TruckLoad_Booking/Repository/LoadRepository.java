package com.example.TruckLoad_Booking.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.TruckLoad_Booking.Model.Load;

public interface LoadRepository extends JpaRepository<Load, Integer> {

    List<Load> findByClient_ClientId(Integer clientId);

    List<Load> findByStatus(String status);
}
