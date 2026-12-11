package com.example.TruckLoad_Booking.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.TruckLoad_Booking.DTO.RegistrationRequest;
import com.example.TruckLoad_Booking.Model.Client;
import com.example.TruckLoad_Booking.Model.User;
import com.example.TruckLoad_Booking.Repository.ClientRepository;
import com.example.TruckLoad_Booking.Repository.UserRepository;

import jakarta.transaction.Transactional;

@Service 
public class RegistractionService {
     
    @Autowired
    private UserRepository userepo;
    
    @Autowired 
    private ClientRepository clientrepo;

    @Autowired
    private PasswordEncoder passEncoder;

   
    @Transactional 
    public String registerClient(RegistrationRequest request) {

      

        if (userepo.existsByEmail(request.getEmail())) {

            throw new RuntimeException("Email already registered");
        }

        User user = new User();

               user.setEmail(request.getEmail());

        user.setPassword(
            passEncoder.encode(request.getPassword())
        );

        user.setRole("CLIENT");

        User savedUser=userepo.save(user);


        Client client = new Client();


        client.setName(request.getName());

        client.setPhone(request.getPhone());

        client.setCompanyName(request.getCompanyName());

        client.setAddress(request.getAddress());

        client.setUser(savedUser);

        clientrepo.save(client);

        return "Client Registration Successful";
    
}

    public String registerclient(RegistrationRequest request) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}