package org.example.query;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "order_query")
public class OrderQuery {

    @Id
    private Long id;

    private String client;

    private double montant;
}
