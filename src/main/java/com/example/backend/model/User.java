package com.example.backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class User {
   // we have to write the database code here
    // tables
    // primary key and all

    @Id
    private long id;
    private String name;
    private String email;

}
