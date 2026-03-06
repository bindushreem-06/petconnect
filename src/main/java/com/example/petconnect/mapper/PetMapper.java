package com.example.petconnect.mapper;

import com.example.petconnect.data.dto.PetRequestDto;
import com.example.petconnect.data.dto.PetResponseDto;
import com.example.petconnect.data.entity.Pet;

public class PetMapper {

    private PetMapper() {}

    public static Pet toEntity(PetRequestDto requestDto) {

        Pet pet = new Pet();

        pet.setPetName(requestDto.getPetName());
        pet.setPetType(requestDto.getPetType());
        pet.setLocation(requestDto.getLocation());
        pet.setDescription(requestDto.getDescription());
        pet.setContact(requestDto.getContact());
        pet.setStatus(requestDto.getStatus());

        return pet;
    }

    public static PetResponseDto toResponseDto(Pet pet) {

        PetResponseDto dto = new PetResponseDto();

        dto.setId(pet.getId());
        dto.setPetName(pet.getPetName());
        dto.setPetType(pet.getPetType());
        dto.setLocation(pet.getLocation());
        dto.setDescription(pet.getDescription());
        dto.setContact(pet.getContact());
        dto.setStatus(pet.getStatus());

        // map owner -> userId
        if (pet.getOwner() != null) {
            dto.setUserId(pet.getOwner().getId());
        }

        // generate image URL
        dto.setImageUrl("/api/pets/" + pet.getId() + "/image");

        return dto;
    }
}