package com.example.petconnect.mapper;

import com.example.petconnect.data.dto.PetSightingRequestDto;
import com.example.petconnect.data.dto.PetSightingResponseDto;
import com.example.petconnect.data.entity.PetSighting;

public class PetSightingMapper {

    private PetSightingMapper() {}

    public static PetSighting toEntity(PetSightingRequestDto requestDto) {

        PetSighting sighting = new PetSighting();

        sighting.setLocation(requestDto.getLocation());
        sighting.setMessage(requestDto.getMessage());

        return sighting;
    }

    public static PetSightingResponseDto toResponseDto(PetSighting sighting) {

        PetSightingResponseDto dto = new PetSightingResponseDto();

        dto.setId(sighting.getId());
        dto.setLocation(sighting.getLocation());
        dto.setMessage(sighting.getMessage());
        dto.setCreatedAt(sighting.getCreatedAt());

        // map pet -> petId
        if (sighting.getPet() != null) {
            dto.setPetId(sighting.getPet().getId());
        }

        // map finder -> finderId
        if (sighting.getFinder() != null) {
            dto.setFinderId(sighting.getFinder().getId());
        }

        // generate image URL
        dto.setImageUrl("/api/sightings/" + sighting.getId() + "/image");

        return dto;
    }
}