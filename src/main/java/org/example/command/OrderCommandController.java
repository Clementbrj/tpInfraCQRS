package org.example.command;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/commands/orders")
public class OrderCommandController {

    private final OrderCommandService service;

    public OrderCommandController(OrderCommandService service) {
        this.service = service;
    }

    @PostMapping
    public void create(
            @RequestParam("client") String client,
            @RequestParam("montant") double montant
    ) {
        service.createOrder(client, montant);
    }
}
