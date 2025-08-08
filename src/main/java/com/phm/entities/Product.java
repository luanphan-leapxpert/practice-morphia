package com.phm.entities;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;
import lombok.Data;

@Entity("products")
@Data
public class Product {
    @Id
    private String id;
    private String name;
    private double price;

    // Getters and setters
}