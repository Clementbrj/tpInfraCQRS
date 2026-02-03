package org.example.query;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/queries/orders")
class OrderQueryController {

    private final OrderQueryRepository readRepo;

    public OrderQueryController(OrderQueryRepository readRepo) {
        this.readRepo = readRepo;
    }

    @GetMapping
    public List<OrderQuery> findAll() {
        return readRepo.findAll();
    }
}