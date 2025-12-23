package org.example.service;

import org.example.model.Payment;
import org.example.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDateTime;

@Service
public class PaymentService {
    @Autowired
    PaymentRepository paymentRepository;

    public Payment createPayment(Payment payment) {
        payment.setPaymentDate(LocalDateTime.now());
        payment.setStatus("SUCCESS");
        return paymentRepository.save(payment);
    }

    public Payment getPaymentDetails(Long orderId){
       return paymentRepository.findByOrderId(orderId);
    }

    public ResponseEntity<String> updatePaymentStatus(
             Long orderId,
             String newStatus) {
        Payment payment = paymentRepository.findByOrderId(orderId);

        if (payment == null) {
            return ResponseEntity.notFound().build();
        }
        payment.setStatus(newStatus);
        paymentRepository.save(payment);

        return ResponseEntity.ok("Payment status updated to: " + newStatus);
    }

    public ResponseEntity<String> deletePayment(Long orderId) {
        Payment payment=paymentRepository.findByOrderId(orderId);

        if(payment==null){
            return ResponseEntity.notFound().build();
        }
        paymentRepository.delete(payment);
        return ResponseEntity.ok("Payment deleted for orderID: " + orderId);
    }
}
