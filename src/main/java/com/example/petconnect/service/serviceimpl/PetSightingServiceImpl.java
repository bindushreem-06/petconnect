package com.example.petconnect.service.serviceimpl;

import com.example.petconnect.advice.ResourceNotFoundException;
import com.example.petconnect.data.dto.PetSightingRequestDto;
import com.example.petconnect.data.dto.PetSightingResponseDto;
import com.example.petconnect.data.entity.Pet;
import com.example.petconnect.data.entity.PetSighting;
import com.example.petconnect.data.entity.User;
import com.example.petconnect.data.repository.PetRepository;
import com.example.petconnect.data.repository.PetSightingRepository;
import com.example.petconnect.data.repository.UserRepository;
import com.example.petconnect.mapper.PetSightingMapper;
import com.example.petconnect.service.PetSightingService;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PetSightingServiceImpl implements PetSightingService {

    private final PetSightingRepository petSightingRepository;
    private final PetRepository petRepository;
    private final UserRepository userRepository;

    public PetSightingServiceImpl(
            PetSightingRepository petSightingRepository,
            PetRepository petRepository,
            UserRepository userRepository) {

        this.petSightingRepository = petSightingRepository;
        this.petRepository = petRepository;
        this.userRepository = userRepository;
    }


    // REPORT SIGHTING
    @Override
    public PetSightingResponseDto reportSighting(
            Long petId,
            PetSightingRequestDto requestDto,
            Long userId) {

        Pet pet = petRepository.findById(petId)
                .orElseThrow(() -> new ResourceNotFoundException("Pet not found"));

        User finder = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        PetSighting sighting = PetSightingMapper.toEntity(requestDto);

        sighting.setPet(pet);
        sighting.setFinder(finder);
        sighting.setCreatedAt(LocalDateTime.now());

        try {
            if (requestDto.getImage() != null && !requestDto.getImage().isEmpty()) {
                sighting.setImage(requestDto.getImage().getBytes());
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to store sighting image");
        }

        PetSighting saved = petSightingRepository.save(sighting);

        return PetSightingMapper.toResponseDto(saved);
    }


    // GET SIGHTINGS BY PET
    @Override
    public List<PetSightingResponseDto> getSightingsByPet(Long petId) {

        List<PetSighting> sightings =
                petSightingRepository.findByPetIdOrderByCreatedAtDesc(petId);

        return sightings
                .stream()
                .map(PetSightingMapper::toResponseDto)
                .collect(Collectors.toList());
    }


    // GET SIGHTING ENTITY (for image endpoint)
    @Override
    public PetSighting getSightingEntity(Long id) {

        return petSightingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sighting not found"));
    }
}