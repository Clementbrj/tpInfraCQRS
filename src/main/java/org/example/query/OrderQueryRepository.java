package org.example.query;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface OrderQueryRepository extends JpaRepository<OrderQuery, Long> {

    @Query("select sum(o.montant) from OrderQuery o")
    Double sumMontants();
}
