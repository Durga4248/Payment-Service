package org.example.kafka.event;

import java.math.BigDecimal;

public class OrderCreatedEvent {
    private Long orderId;
    private Double amount;

    public OrderCreatedEvent() {

    }

    public OrderCreatedEvent(Long orderId, Double amount) {
        this.orderId = orderId;
        this.amount = amount;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Long getOrderId() {
        return orderId;
    }

    public double getAmount() {
        return amount;
    }
}
