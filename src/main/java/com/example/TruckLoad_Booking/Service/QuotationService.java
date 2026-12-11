package com.example.TruckLoad_Booking.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TruckLoad_Booking.DTO.QuotationRequest;
import com.example.TruckLoad_Booking.Model.Load;
import com.example.TruckLoad_Booking.Model.Quotation;
import com.example.TruckLoad_Booking.Model.Truck;
import com.example.TruckLoad_Booking.Model.TruckOwner;
import com.example.TruckLoad_Booking.Repository.LoadRepository;
import com.example.TruckLoad_Booking.Repository.QuotationRepository;
import com.example.TruckLoad_Booking.Repository.TruckOwnerRepository;
import com.example.TruckLoad_Booking.Repository.TruckRepository;

@Service
public class QuotationService {

    @Autowired
    private QuotationRepository quotationrepo;

    @Autowired
    private LoadRepository loadrepo;

    @Autowired
    private TruckRepository truckrepo;

    @Autowired
    private TruckOwnerRepository truckownerrepo;

    public String submitQuotation(QuotationRequest request) {

        Optional<Load> load = loadrepo.findById(request.getLoadId());

        if (load.isEmpty()) {
            return "Load Not Found";
        }

        Optional<Truck> truck = truckrepo.findById(request.getTruckId());

        if (truck.isEmpty()) {
            return "Truck Not Found";
        }

        Optional<TruckOwner> owner = truckownerrepo.findById(request.getOwnerId());

        if (owner.isEmpty()) {
            return "Truck Owner Not Found";
        }

        Load l = load.get();

        if (!"OPEN".equalsIgnoreCase(l.getStatus())) {
            return "Load is not open for quotation";
        }

        Truck t = truck.get();
        TruckOwner o = owner.get();

        if (!t.getTruckOwner().getOwnerId().equals(o.getOwnerId())) {
            return "Truck does not belong to this Truck Owner";
        }

        Quotation q = new Quotation();
        q.setLoad(l);
        q.setTruck(t);
        q.setTruckOwner(o);
        q.setPrice(request.getPrice());
        q.setNotes(request.getNotes());
        q.setStatus("PENDING");

        quotationrepo.save(q);

        return "Quotation Submitted Successfully";
    }

    public List<Quotation> getQuotationsByLoad(Integer loadId) {

        return quotationrepo.findByLoad_LoadId(loadId);
    }

    public String updateQuotationStatus(Integer id, String status) {

        Optional<Quotation> quotation = quotationrepo.findById(id);

        if (quotation.isEmpty()) {
            return "Quotation Not Found";
        }

        if (status == null || (!status.equalsIgnoreCase("ACCEPTED") && !status.equalsIgnoreCase("REJECTED"))) {
            return "Invalid Quotation Status. Use ACCEPTED or REJECTED";
        }

        Quotation q = quotation.get();
        String normalizedStatus = status.toUpperCase();
        q.setStatus(normalizedStatus);

        quotationrepo.save(q);

        return "Quotation " + normalizedStatus + " Successfully";
    }
}
