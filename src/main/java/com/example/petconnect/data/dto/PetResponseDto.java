package com.example.petconnect.data.dto;

import lombok.Data;

@Data
public class PetResponseDto {

    private Long id;
    private String petName;
    private String petType;
    private String location;
    private String description;
    private String imageUrl;
    private String contact;
    private String status;
    private Long userId;
}