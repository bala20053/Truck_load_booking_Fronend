package com.example.TruckLoad_Booking.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.TruckLoad_Booking.Model.User;

public interface UserRepository extends JpaRepository<User,Integer> {

    boolean existsByEmail(String email);

    boolean existsByRoleIgnoreCase(String role);

    Optional<User> findByEmail(String email);
    
}
