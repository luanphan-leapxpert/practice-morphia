package com.phm.entities;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;
import dev.morphia.annotations.Reference;
import lombok.Data;

import java.util.Date;

@Entity("customers")
@Data
public class Customer {
    @Id
    private String userId;
    private Date lastBuyDate;

    @Reference
    private User user;

    // Getters and setters
}