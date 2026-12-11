package com.example.TruckLoad_Booking.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TruckLoad_Booking.DTO.LoadRequest;
import com.example.TruckLoad_Booking.Model.Client;
import com.example.TruckLoad_Booking.Model.Load;
import com.example.TruckLoad_Booking.Repository.ClientRepository;
import com.example.TruckLoad_Booking.Repository.LoadRepository;

@Service
public class LoadService {

    @Autowired
    private LoadRepository loadrepo;

    @Autowired
    private ClientRepository clientrepo;

    public String createLoad(LoadRequest request) {

        Optional<Client> client = clientrepo.findById(request.getClientId());

        if (client.isEmpty()) {
            return "Client Not Found";
        }

        Load l = new Load();
        l.setPickupLocation(request.getPickupLocation());
        l.setDropLocation(request.getDropLocation());
        l.setMaterialType(request.getMaterialType());
        l.setWeight(request.getWeight());
        l.setRequiredTruckType(request.getRequiredTruckType());
        l.setPickupDate(request.getPickupDate());
        l.setStatus("OPEN");
        l.setClient(client.get());

        loadrepo.save(l);

        return "Load Created Successfully";
    }

    public Optional<Load> getLoadById(Integer id) {

        return loadrepo.findById(id);
    }

    public List<Load> getLoadsByClient(Integer clientId) {

        return loadrepo.findByClient_ClientId(clientId);
    }

    public String updateLoad(Integer id, LoadRequest request) {

        Optional<Load> load = loadrepo.findById(id);

        if (load.isPresent()) {

            Load l = load.get();

            if (request.getPickupLocation() != null) {
                l.setPickupLocation(request.getPickupLocation());
            }

            if (request.getDropLocation() != null) {
                l.setDropLocation(request.getDropLocation());
            }

            if (request.getMaterialType() != null) {
                l.setMaterialType(request.getMaterialType());
            }

            if (request.getWeight() != null) {
                l.setWeight(request.getWeight());
            }

            if (request.getRequiredTruckType() != null) {
                l.setRequiredTruckType(request.getRequiredTruckType());
            }

            if (request.getPickupDate() != null) {
                l.setPickupDate(request.getPickupDate());
            }

            if (request.getStatus() != null) {
                l.setStatus(request.getStatus());
            }

            loadrepo.save(l);

            return "Load Updated Successfully";
        }
        else {

            return "Load Not Found";
        }
    }

    public String deleteLoad(Integer id) {

        Optional<Load> load = loadrepo.findById(id);

        if (load.isPresent()) {

            loadrepo.delete(load.get());

            return "Load Deleted Successfully";
        }
        else {

            return "Load Not Found";
        }
    }
}
