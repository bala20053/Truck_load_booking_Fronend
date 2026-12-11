package com.example.TruckLoad_Booking.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.TruckLoad_Booking.Model.Client;

public interface ClientRepository extends JpaRepository<Client, Integer>{

    Optional<Client> findByUser_UserId(Integer userId);

}
