package org.example.command;

import org.example.events.OrderCreatedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class OrderCommandService {

    private final OrderCommandRepository repo;
    private final ApplicationEventPublisher publisher;

    public OrderCommandService(OrderCommandRepository repo, ApplicationEventPublisher publisher) {
        this.repo = repo;
        this.publisher = publisher;
    }

    public void createOrder(String product, int quantity) {
        OrderCommand order = new OrderCommand();
        order.setProduct(product);
        order.setQuantity(quantity);
        order = repo.save(order);

        // publie un événement pour le read model
        publisher.publishEvent(new OrderCreatedEvent(order.getId(), product, quantity));
        System.out.println("Event propagé : OrderCreatedEvent, orderId=" + order.getId());
    }
}