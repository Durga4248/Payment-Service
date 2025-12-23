package org.example.kafka.producer;

import org.example.kafka.event.PaymentResultEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentEventProducer {
    private final KafkaTemplate<String, PaymentResultEvent> kafkaTemplate;


    public PaymentEventProducer(KafkaTemplate<String, PaymentResultEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendPaymentResult(Long orderId, String status) {
        PaymentResultEvent event = new PaymentResultEvent();
        event.setOrderId(orderId);
        event.setStatus(status);

        kafkaTemplate.send(
                "payment-result",
                orderId.toString(),
                event
        );
    }
}
