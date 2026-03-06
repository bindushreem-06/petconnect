package com.example.petconnect.service;

import com.example.petconnect.data.dto.PetSightingRequestDto;
import com.example.petconnect.data.dto.PetSightingResponseDto;
import com.example.petconnect.data.entity.PetSighting;

import java.util.List;

public interface PetSightingService {

    PetSightingResponseDto reportSighting(Long petId, PetSightingRequestDto requestDto, Long userId);

    List<PetSightingResponseDto> getSightingsByPet(Long petId);

    PetSighting getSightingEntity(Long id);
}