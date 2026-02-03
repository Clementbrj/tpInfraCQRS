package org.example.events;

import org.example.query.OrderQuery;
import org.example.query.OrderQueryRepository;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventListener {

    private final OrderQueryRepository queryRepository;

    public OrderEventListener(OrderQueryRepository queryRepository) {
        this.queryRepository = queryRepository;
    }

    @EventListener
    public void onOrderCreated(OrderCreatedEvent event) {
        // Log pour debug
        System.out.println("Event reçu : OrderCreatedEvent, orderId=" + event.orderId());

        // Mise à jour du read model
        OrderQuery orderView = new OrderQuery(event.orderId(), event.product(), event.quantity());
        queryRepository.save(orderView);
    }
}
