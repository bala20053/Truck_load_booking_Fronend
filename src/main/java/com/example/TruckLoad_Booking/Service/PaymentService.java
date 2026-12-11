package com.example.TruckLoad_Booking.Service;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TruckLoad_Booking.DTO.PaymentRequest;
import com.example.TruckLoad_Booking.Model.Booking;
import com.example.TruckLoad_Booking.Model.Payment;
import com.example.TruckLoad_Booking.Repository.BookingRepository;
import com.example.TruckLoad_Booking.Repository.PaymentRepository;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentrepo;

    @Autowired
    private BookingRepository bookingrepo;

    public Object createPayment(PaymentRequest request) {

        Optional<Booking> booking = bookingrepo.findById(request.getBookingId());

        if (booking.isEmpty()) {
            return "Booking Not Found";
        }

        Booking b = booking.get();

        if ("CANCELLED".equalsIgnoreCase(b.getBookingStatus())) {
            return "Cannot Create Payment for a Cancelled Booking";
        }

        if (paymentrepo.existsByBooking_BookingId(request.getBookingId())) {
            return "Payment Already Exists for This Booking";
        }

        String normalizedMethod = request.getPaymentMethod().trim().toUpperCase();

        if (!normalizedMethod.equals("UPI")
                && !normalizedMethod.equals("CARD")
                && !normalizedMethod.equals("CREDIT_CARD")
                && !normalizedMethod.equals("DEBIT_CARD")
                && !normalizedMethod.equals("BANK_TRANSFER")
                && !normalizedMethod.equals("CASH")) {
            return "Invalid Payment Method. Use UPI, CARD, CREDIT_CARD, DEBIT_CARD, BANK_TRANSFER, or CASH";
        }

        Payment payment = new Payment();
        payment.setBooking(b);
        payment.setAmount(request.getAmount());
        payment.setPaymentMethod(normalizedMethod);
        payment.setTransactionId("SIM-" + System.currentTimeMillis());
        payment.setPaymentDate(LocalDate.now().toString());

        // This is a local simulation, not a real payment gateway.
        if (b.getTotalAmount() != null
                && Double.compare(request.getAmount(), b.getTotalAmount()) == 0) {
            payment.setPaymentStatus("SUCCESS");
        }
        else {
            payment.setPaymentStatus("FAILED");
        }

        return paymentrepo.save(payment);
    }

    public Optional<Payment> getPaymentById(Integer id) {

        return paymentrepo.findById(id);
    }

    public String updatePaymentStatus(Integer id, String status) {

        Optional<Payment> payment = paymentrepo.findById(id);

        if (payment.isEmpty()) {
            return "Payment Not Found";
        }

        if (status == null
                || (!status.equalsIgnoreCase("SUCCESS") && !status.equalsIgnoreCase("FAILED"))) {
            return "Invalid Payment Status. Use SUCCESS or FAILED";
        }

        Payment p = payment.get();
        String normalizedStatus = status.toUpperCase();

        if ("SUCCESS".equals(normalizedStatus)) {
            Booking b = p.getBooking();

            if ("CANCELLED".equalsIgnoreCase(b.getBookingStatus())) {
                return "Cannot Mark Payment Successful for a Cancelled Booking";
            }

            if (b.getTotalAmount() == null
                    || Double.compare(p.getAmount(), b.getTotalAmount()) != 0) {
                return "Payment Amount Does Not Match Booking Total Amount";
            }
        }

        p.setPaymentStatus(normalizedStatus);
        paymentrepo.save(p);

        return "Payment Status Updated to " + normalizedStatus;
    }
}
