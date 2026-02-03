package org.example.events;

public record OrderCreatedEvent(Long orderId, String client, double montant) {}
