package org.example.command;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "order_command")
class OrderCommand {
    @Id
    @GeneratedValue
    private Long id;
    
    private String product;
    
    private int quantity;
}