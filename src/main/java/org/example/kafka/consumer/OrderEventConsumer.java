package org.example.kafka.consumer;

import org.example.kafka.event.OrderCreatedEvent;
import org.example.kafka.producer.PaymentEventProducer;
import org.example.model.Payment;
import org.example.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class OrderEventConsumer {

    @Autowired
    PaymentRepository paymentRepository;

    @Autowired
    PaymentEventProducer paymentEventProducer;

    @KafkaListener(
            topics = "order-created",
            groupId = "payment-service-group"
    )
    public void consumeOrderCreated(OrderCreatedEvent event) {

        Payment payment = new Payment();
        payment.setOrderId(event.getOrderId());
        payment.setAmount(event.getAmount());
        payment.setPaymentDate(LocalDateTime.now());
        payment.setPaymentMethod("UPI");
        payment.setStatus("SUCCESS");

        paymentRepository.save(payment);

        paymentEventProducer.sendPaymentResult(
                event.getOrderId(),
                "SUCCESS"
        );
    }
}
