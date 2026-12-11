package com.example.TruckLoad_Booking.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.TruckLoad_Booking.DTO.ChangePassword;
import com.example.TruckLoad_Booking.Model.Client;
import com.example.TruckLoad_Booking.Service.ClientService;

@RestController 
@RequestMapping ("/getclient")
public class ClientController {

   @Autowired 
    private ClientService clientser;

    // get Client details
    @GetMapping ("/getspefic/{id}")
    public Client getClient(@PathVariable Integer id){
        
        Optional<Client> client=clientser.getclientByid(id);

        if(client.isPresent()){
            return client.get();
        }
        else{
            return null;
        }
    }
    
    // Update the client details
    @PutMapping("/updateClient/{id}")
    public String updateClient(@PathVariable Integer id, @RequestBody Client client){

        return clientser.updateClient(id, client);
        
    }

    // get the client details in profile
    @GetMapping("/profile")
    public Object getProfile(@RequestParam Integer id){

        Optional<Client> client=clientser.getProfile(id);
        
        if(client.isPresent()){
            return client.get();
        }
        else{
            return "Client Profile Not Found";
        }

    }

    // Change Password

    @PutMapping ("/changePass")
    public String changePassword(@RequestParam Integer id,@RequestBody ChangePassword pass){

        return  clientser.changePass(id, pass);
    }

    // Get all clients
    @GetMapping("/all")
    public List<Client> getAllClients() {

        return clientser.getAllClients();
    }

    // Delete client by ID
    @DeleteMapping("/delete/{id}")
    public String deleteClient(@PathVariable Integer id) {

        return clientser.deleteClient(id);
    }


}
