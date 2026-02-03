package org.example.events;

import org.example.query.OrderQuery;
import org.example.query.OrderQueryRepository;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventListener {

    private final OrderQueryRepository repo;

    public OrderEventListener(OrderQueryRepository repo) {
        this.repo = repo;
    }

    @EventListener
    public void onOrderCreated(OrderCreatedEvent event) {
        System.out.println("Event reçu (READ) : " + event.orderId());

        OrderQuery view = new OrderQuery(
                event.orderId(),
                event.client(),
                event.montant()
        );

        repo.save(view);
    }
}
