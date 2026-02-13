package com.example.backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Preference {
    @Id
    private long id;
    private String userId;

    private String foodChoice;
    private String movieType;
    private String travelType;
}

