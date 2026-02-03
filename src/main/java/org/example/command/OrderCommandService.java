package org.example.command;

import org.example.events.OrderCreatedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class OrderCommandService {

    private final OrderCommandRepository repo;
    private final ApplicationEventPublisher publisher;

    public OrderCommandService(OrderCommandRepository repo,
                               ApplicationEventPublisher publisher) {
        this.repo = repo;
        this.publisher = publisher;
    }

    public void createOrder(String client, double montant) {
        OrderCommand order = new OrderCommand();
        order.setClient(client);
        order.setMontant(montant);

        order = repo.save(order);

        publisher.publishEvent(
                new OrderCreatedEvent(order.getId(), client, montant)
        );

        System.out.println("Event publié : " + order.getId());
    }
}
