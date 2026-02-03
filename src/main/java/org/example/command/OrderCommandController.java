package org.example.command;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/commands/orders")
class OrderCommandController {

    private final OrderCommandService service;

    public OrderCommandController(OrderCommandService service) {
        this.service = service;
    }

    @PostMapping
    public void create(@RequestParam("product") String product, @RequestParam("quantity") int quantity) {
        service.createOrder(product, quantity);
    }
}