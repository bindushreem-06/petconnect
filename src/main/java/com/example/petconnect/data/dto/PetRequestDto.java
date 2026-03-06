package com.example.petconnect.data.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;


@Data
public class PetRequestDto {

    @NotBlank(message = "Pet name is required")
    private String petName;

    @NotBlank(message = "Pet type is required")
    private String petType;

    @NotBlank(message = "Location is required")
    private String location;

    @Size(max = 1000, message = "Description can be maximum 1000 characters")
    private String description;

    @NotBlank(message = "Contact is required")
    private String contact;

    @NotBlank(message = "Status is required")
    private String status;

    private MultipartFile image;
}