package com.example.petconnect.service.serviceimpl;

import com.example.petconnect.advice.ResourceNotFoundException;
import com.example.petconnect.data.dto.PetRequestDto;
import com.example.petconnect.data.dto.PetResponseDto;
import com.example.petconnect.data.entity.Pet;
import com.example.petconnect.data.entity.User;
import com.example.petconnect.data.repository.PetRepository;
import com.example.petconnect.data.repository.UserRepository;
import com.example.petconnect.mapper.PetMapper;
import com.example.petconnect.service.PetService;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PetServiceImpl implements PetService {

    private final PetRepository petRepository;
    private final UserRepository userRepository;

    public PetServiceImpl(PetRepository petRepository,
                          UserRepository userRepository) {
        this.petRepository = petRepository;
        this.userRepository = userRepository;
    }

    // CREATE PET
    @Override
    public PetResponseDto createPet(PetRequestDto requestDto, Long userId) {

        Pet pet = PetMapper.toEntity(requestDto);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        pet.setOwner(user);

        try {
            if (requestDto.getImage() != null && !requestDto.getImage().isEmpty()) {
                pet.setImage(requestDto.getImage().getBytes());
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to store image", e);
        }

        Pet savedPet = petRepository.save(pet);

        return PetMapper.toResponseDto(savedPet);
    }


    // GET ALL PETS
    @Override
    public List<PetResponseDto> getAllPets() {

        return petRepository.findAll()
                .stream()
                .map(PetMapper::toResponseDto)
                .collect(Collectors.toList());
    }


    // GET PET BY ID
    @Override
    public PetResponseDto getPetById(Long id) {

        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pet not found"));

        return PetMapper.toResponseDto(pet);
    }


    // UPDATE PET
    @Override
    public PetResponseDto updatePet(Long id, PetRequestDto requestDto, Long userId) {

        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pet not found"));

        // owner validation
        if (!pet.getOwner().getId().equals(userId)) {
            throw new AccessDeniedException("You can only update your own pet");
        }

        if (requestDto.getPetName() != null)
            pet.setPetName(requestDto.getPetName());

        if (requestDto.getPetType() != null)
            pet.setPetType(requestDto.getPetType());

        if (requestDto.getLocation() != null)
            pet.setLocation(requestDto.getLocation());

        if (requestDto.getDescription() != null)
            pet.setDescription(requestDto.getDescription());

        if (requestDto.getContact() != null)
            pet.setContact(requestDto.getContact());

        if (requestDto.getStatus() != null)
            pet.setStatus(requestDto.getStatus());

        try {
            if (requestDto.getImage() != null && !requestDto.getImage().isEmpty()) {
                pet.setImage(requestDto.getImage().getBytes());
            }
        } catch (IOException e) {
            throw new RuntimeException("Image update failed");
        }

        Pet updated = petRepository.save(pet);

        return PetMapper.toResponseDto(updated);
    }


    // USER DELETE OWN PET
    @Override
    public void deleteMyPet(Long id, Long userId) {

        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pet not found"));

        if (!pet.getOwner().getId().equals(userId)) {
            throw new AccessDeniedException("You can delete only your own pet");
        }

        petRepository.delete(pet);
    }


    // ADMIN DELETE
    @Override
    public void deletePetByAdmin(Long id) {

        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pet not found"));

        petRepository.delete(pet);
    }


    // GET PET ENTITY
    @Override
    public Pet getPetEntity(Long id) {

        return petRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pet not found"));
    }


    // GET LOST PETS
    @Override
    public List<PetResponseDto> getLostPets() {

        return petRepository.findByStatus("LOST")
                .stream()
                .map(PetMapper::toResponseDto)
                .toList();
    }
}