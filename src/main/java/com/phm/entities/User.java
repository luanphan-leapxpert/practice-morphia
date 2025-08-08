package com.phm.entities;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;
import dev.morphia.annotations.Property;
import lombok.Data;

@Entity("users")
@Data
public class User {
    @Id
    private String id;

    @Property("name")
    private String name;

    @Property("address")
    private String address;

    @Property("role")
    private String role;

    // Getters and setters
}