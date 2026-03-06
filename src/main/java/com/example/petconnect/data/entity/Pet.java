package com.example.petconnect.data.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String petName;
    private String petType;
    private String location;

    @Column(length = 1000)
    private String description;

    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] image;

    private String contact;

    private String status;

    // Relationship with User
    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;
}