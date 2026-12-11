package com.example.TruckLoad_Booking.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.TruckLoad_Booking.DTO.QuotationRequest;
import com.example.TruckLoad_Booking.Model.Quotation;
import com.example.TruckLoad_Booking.Service.QuotationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/quotation")
public class QuotationController {

    @Autowired
    private QuotationService quotationsev;

    // 1. Submit a quotation for a load
    @PostMapping("/submit")
    public String submitQuotation(@Valid @RequestBody QuotationRequest request) {

        return quotationsev.submitQuotation(request);
    }

    // 2. Get all quotations for a load
    @GetMapping("/load/{loadId}")
    public List<Quotation> getQuotationsByLoad(@PathVariable Integer loadId) {

        return quotationsev.getQuotationsByLoad(loadId);
    }

    // 3. Accept or Reject a quotation
    @PutMapping("/status/{id}")
    public String updateQuotationStatus(@PathVariable Integer id, @RequestParam String status) {

        return quotationsev.updateQuotationStatus(id, status);
    }
}
