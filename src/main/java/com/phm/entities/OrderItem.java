package com.phm.entities;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;
import dev.morphia.annotations.Reference;
import lombok.Data;

@Entity("order_items")
@Data
public class OrderItem {
    @Id
    private String id;

    @Reference
    private Order order;

    @Reference
    private Product product;

    private double price;

    // Getters and setters
}