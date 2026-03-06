package com.example.petconnect.data.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class PetSighting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String location;

    private String message;

    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] image;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "pet_id")
    private Pet pet;

    @ManyToOne
    @JoinColumn(name = "finder_id")
    private User finder;
}