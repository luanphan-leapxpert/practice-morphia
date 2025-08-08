package com.phm.entities;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;
import dev.morphia.annotations.Reference;
import lombok.Data;

import java.util.Date;

@Entity("employees")
@Data
public class Employee {
    @Id
    private String userId;
    private Date onboardingDate;

    @Reference
    private User user;

    // Getters and setters
}