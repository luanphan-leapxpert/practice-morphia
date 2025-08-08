package com.phm.entities;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;
import dev.morphia.annotations.Reference;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Entity("orders")
@Data
public class Order {
    @Id
    private String id;
    private Date createdDate;
    private double value;

    @Reference
    private Employee employee;

    @Reference
    private Customer customer;

    // Getters and setters
}