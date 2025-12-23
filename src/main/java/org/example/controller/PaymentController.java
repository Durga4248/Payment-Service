package org.example.controller;

import org.example.model.Payment;
import org.example.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    PaymentService paymentService;

    @PostMapping("/createPayment")
    public Payment createPayment(@RequestBody Payment payment) {
        return paymentService.createPayment(payment);
    }

    @GetMapping("/getPaymentDetails/{orderId}")
    public Payment getPaymentDetails(@PathVariable Long orderId){
        return paymentService.getPaymentDetails(orderId);
    }

    @DeleteMapping("/deleteByOrder/{orderId}")
    public ResponseEntity<String> deletePayment(@PathVariable Long orderId) {
       return paymentService.deletePayment(orderId);
    }

    @PutMapping("/updateStatus/{orderId}")
    public ResponseEntity<String> updatePaymentStatus(
            @PathVariable Long orderId,
            @RequestBody String newStatus) {

        return paymentService.updatePaymentStatus(orderId,newStatus);
    }


}
