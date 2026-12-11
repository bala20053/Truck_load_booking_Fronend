package com.example.TruckLoad_Booking.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table (name="clients") 
@Data 
public class Client {
    @Id 
    @GeneratedValue (strategy=GenerationType.IDENTITY)
    private Integer clientId;

    private  String name;

    private String phone;

    private String companyName;

    private  String address;

    @OneToOne
    @JoinColumn (name="user_id", unique = true)
    private User user;


}
