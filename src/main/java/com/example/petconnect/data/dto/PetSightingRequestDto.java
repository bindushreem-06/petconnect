package com.example.petconnect.data.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class PetSightingRequestDto {

    @NotBlank(message = "Location is required")
    private String location;

    @NotBlank(message = "Message is required")
    private String message;

    private MultipartFile image;
}