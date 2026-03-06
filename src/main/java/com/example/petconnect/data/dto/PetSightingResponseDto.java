package com.example.petconnect.data.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PetSightingResponseDto {

    private Long id;

    private Long petId;

    private Long finderId;

    private String location;

    private String message;

    private String imageUrl;

    private LocalDateTime createdAt;
}