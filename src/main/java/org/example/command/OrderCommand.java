package org.example.command;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "order_command")
public class OrderCommand {

    @Id
    @GeneratedValue
    private Long id;

    private String client;

    private double montant;
}
