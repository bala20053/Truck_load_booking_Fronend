package com.example.TruckLoad_Booking.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.TruckLoad_Booking.DTO.LoginResponse;
import com.example.TruckLoad_Booking.DTO.LoginRequest;
import com.example.TruckLoad_Booking.Model.Client;
import com.example.TruckLoad_Booking.Model.TruckOwner;
import com.example.TruckLoad_Booking.Model.User;
import com.example.TruckLoad_Booking.Repository.ClientRepository;
import com.example.TruckLoad_Booking.Repository.TruckOwnerRepository;
import com.example.TruckLoad_Booking.Repository.UserRepository;

@Service 
public class LoginService {

    @Autowired 
    private UserRepository userepo;

    @Autowired
      private PasswordEncoder passEncoder;

    @Autowired
    private ClientRepository clientrepo;

    @Autowired
    private TruckOwnerRepository truckownerrepo;

    public Object Login(LoginRequest log){

     Optional<User> user=userepo.findByEmail(log.getEmail());

     if(user.isEmpty()){
      return "Incorrect email or password.";
     }

     User existiguser=user.get();
     if(!passEncoder.matches(log.getPassword(),existiguser.getPassword())){

      return "Incorrect email or password.";
     }

      LoginResponse response = new LoginResponse();
      response.setMessage("Login Successful");
      response.setEmail(existiguser.getEmail());
      response.setRole(existiguser.getRole());
      response.setUserId(existiguser.getUserId());

      if ("ADMIN".equalsIgnoreCase(existiguser.getRole())) {
          response.setName(existiguser.getName());
      } else if ("CLIENT".equalsIgnoreCase(existiguser.getRole())) {
          clientrepo.findByUser_UserId(existiguser.getUserId()).ifPresent(client -> {
              response.setProfileId(client.getClientId());
              response.setName(client.getName());
              response.setPhone(client.getPhone());
              response.setCompanyName(client.getCompanyName());
              response.setAddress(client.getAddress());
          });
      } else if ("TRUCK_OWNER".equalsIgnoreCase(existiguser.getRole())) {
          truckownerrepo.findByUser_UserId(existiguser.getUserId()).ifPresent(owner -> {
              response.setProfileId(owner.getOwnerId());
              response.setName(owner.getName());
              response.setPhone(owner.getPhone());
              response.setCompanyName(owner.getCompanyName());
              response.setAddress(owner.getAddress());
          });
      }

      return response;
      
    }
}
