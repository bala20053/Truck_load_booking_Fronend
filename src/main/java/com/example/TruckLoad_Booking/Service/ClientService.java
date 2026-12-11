package com.example.TruckLoad_Booking.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;

import com.example.TruckLoad_Booking.DTO.ChangePassword;
import com.example.TruckLoad_Booking.Model.Client;
import com.example.TruckLoad_Booking.Model.User;
import com.example.TruckLoad_Booking.Repository.ClientRepository;
import com.example.TruckLoad_Booking.Repository.UserRepository;

@Service 
public class ClientService {
     
    @Autowired 
    private ClientRepository clientrepo;

    public Optional<Client> getclientByid(Integer id){

        return clientrepo.findById(id);
    }

    
    public String updateClient(Integer id, Client updateClient){

        Optional<Client> client=clientrepo.findById(id);

             if(client.isPresent()){

                Client c=client.get();

                if(updateClient.getName() != null){
                    c.setName(updateClient.getName());
                }
                if(updateClient.getAddress() != null){
                    c.setAddress(updateClient.getAddress());
                }
                if(updateClient.getCompanyName() != null){
                    c.setCompanyName(updateClient.getCompanyName());
                }
                if(updateClient.getPhone() != null){
                    c.setPhone(updateClient.getPhone());
                }

                clientrepo.save(c);

                return  "Client Details Updated Successfully";
             }
             else{
                
        return "Client Not Found";
             }
    }

    public Optional<Client> getProfile(Integer id){

        return clientrepo.findByUser_UserId(id);
    }

    @Autowired 
     private PasswordEncoder pass;

     @Autowired 
     private UserRepository userepo;
     
    public String changePass(Integer id, ChangePassword password){

        if(password == null || password.getCurrentPassword() == null || password.getCurrentPassword().isBlank()){
            return "Current Password is Required";
        }

        if(password.getNewPassword() == null || password.getNewPassword().length() < 8){
            return "New Password must be at least 8 characters";
        }

        if(password.getConfirmNewPassword() == null){
            return "Confirm Password is Required";
        }

        Optional<User> user=userepo.findById(id);

        if(user.isEmpty()){
            return "User Not Found";
        }

        User u=user.get();

        if(!pass.matches(password.getCurrentPassword(), u.getPassword())){
            return "Current Password is Incorrect";
        }

        if(!password.getNewPassword().equals(password.getConfirmNewPassword())){
            return "New Password and Confirm Password do not match";
        }

        u.setPassword(pass.encode(password.getNewPassword()));
        userepo.save(u);

        return "Password Changed Successfully";
    }

    public List<Client> getAllClients() {

        return clientrepo.findAll();
    }

    public String deleteClient(Integer id) {

        Optional<Client> client = clientrepo.findById(id);

        if (client.isPresent()) {

            Client c = client.get();
            User u = c.getUser();

            clientrepo.delete(c);

            if (u != null) {
                userepo.delete(u);
            }

            return "Client Deleted Successfully";
        }
        else {

            return "Client Not Found";
        }
    }

}

   


