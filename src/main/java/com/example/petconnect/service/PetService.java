package com.example.petconnect.service;

import com.example.petconnect.data.dto.PetRequestDto;
import com.example.petconnect.data.dto.PetResponseDto;
import com.example.petconnect.data.entity.Pet;

import java.util.List;

public interface PetService {

    PetResponseDto createPet(PetRequestDto requestDto, Long userId);

    List<PetResponseDto> getAllPets();

    PetResponseDto getPetById(Long id);

    PetResponseDto updatePet(Long id, PetRequestDto requestDto, Long userId);

    void deleteMyPet(Long id, Long userId);

    void deletePetByAdmin(Long id);

    Pet getPetEntity(Long id);

    List<PetResponseDto> getLostPets();
}