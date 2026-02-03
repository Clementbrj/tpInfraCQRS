package org.example.query;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/queries/orders")
public class OrderQueryController {

    private final OrderQueryRepository readRepo;

    public OrderQueryController(OrderQueryRepository readRepo) {
        this.readRepo = readRepo;
    }

    @GetMapping("/sum")
    public Double sumMontants() {
        return readRepo.sumMontants();
    }
}
