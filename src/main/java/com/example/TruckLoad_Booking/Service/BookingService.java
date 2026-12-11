package com.example.TruckLoad_Booking.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TruckLoad_Booking.DTO.BookingRequest;
import com.example.TruckLoad_Booking.Model.Booking;
import com.example.TruckLoad_Booking.Model.Load;
import com.example.TruckLoad_Booking.Model.Quotation;
import com.example.TruckLoad_Booking.Model.Truck;
import com.example.TruckLoad_Booking.Repository.BookingRepository;
import com.example.TruckLoad_Booking.Repository.LoadRepository;
import com.example.TruckLoad_Booking.Repository.QuotationRepository;
import com.example.TruckLoad_Booking.Repository.TruckRepository;

import jakarta.transaction.Transactional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingrepo;

    @Autowired
    private QuotationRepository quotationrepo;

    @Autowired
    private LoadRepository loadrepo;

    @Autowired
    private TruckRepository truckrepo;

    @Transactional
    public String createBooking(BookingRequest request) {

        Optional<Quotation> quotation = quotationrepo.findById(request.getQuotationId());

        if (quotation.isEmpty()) {
            return "Quotation Not Found";
        }

        if (bookingrepo.existsByQuotation_QuotationId(request.getQuotationId())) {
            return "Booking Already Exists for This Quotation";
        }

        Quotation q = quotation.get();

        if ("REJECTED".equalsIgnoreCase(q.getStatus())) {
            return "Cannot Book a Rejected Quotation";
        }

        Load l = q.getLoad();
        Truck t = q.getTruck();

        if (!"OPEN".equalsIgnoreCase(l.getStatus())) {
            return "Load is Already Booked or Closed";
        }

        if (!t.isAvailable()) {
            return "Truck is Currently Not Available";
        }

        q.setStatus("ACCEPTED");
        quotationrepo.save(q);

        l.setStatus("ASSIGNED");
        loadrepo.save(l);

        t.setAvailable(false);
        truckrepo.save(t);

        Booking b = new Booking();
        b.setLoad(l);
        b.setClient(l.getClient());
        b.setTruck(t);
        b.setTruckOwner(q.getTruckOwner());
        b.setQuotation(q);
        b.setTotalAmount(q.getPrice());
        b.setBookingStatus("CONFIRMED");
        b.setBookingDate(LocalDate.now().toString());

        bookingrepo.save(b);

        return "Booking Created Successfully";
    }

    public Optional<Booking> getBookingById(Integer id) {

        return bookingrepo.findById(id);
    }

    public List<Booking> getBookingsByClient(Integer clientId) {

        return bookingrepo.findByClient_ClientId(clientId);
    }

    @Transactional
    public String updateBookingStatus(Integer id, String status) {

        Optional<Booking> booking = bookingrepo.findById(id);

        if (booking.isEmpty()) {
            return "Booking Not Found";
        }

        if (status == null) {
            return "Booking Status is Required";
        }

        String normalizedStatus = status.toUpperCase();

        if (!normalizedStatus.equals("CONFIRMED")
                && !normalizedStatus.equals("IN_TRANSIT")
                && !normalizedStatus.equals("COMPLETED")
                && !normalizedStatus.equals("CANCELLED")) {
            return "Invalid Status. Use CONFIRMED, IN_TRANSIT, COMPLETED, or CANCELLED";
        }

        Booking b = booking.get();
        b.setBookingStatus(normalizedStatus);
        bookingrepo.save(b);

        Load l = b.getLoad();
        Truck t = b.getTruck();

        if (normalizedStatus.equals("CANCELLED")) {
            l.setStatus("OPEN");
            loadrepo.save(l);

            t.setAvailable(true);
            truckrepo.save(t);
        }
        else if (normalizedStatus.equals("IN_TRANSIT")) {
            l.setStatus("IN_TRANSIT");
            loadrepo.save(l);
        }
        else if (normalizedStatus.equals("COMPLETED")) {
            l.setStatus("DELIVERED");
            loadrepo.save(l);

            t.setAvailable(true);
            truckrepo.save(t);
        }

        return "Booking Status Updated to " + normalizedStatus;
    }
}
