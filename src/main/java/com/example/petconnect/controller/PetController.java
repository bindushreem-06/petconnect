package com.example.petconnect.controller;

import com.example.petconnect.data.dto.PetRequestDto;
import com.example.petconnect.data.dto.PetResponseDto;
import com.example.petconnect.data.entity.Pet;
import com.example.petconnect.idempotency.Idempotent;
import com.example.petconnect.security.SecurityUtils;
import com.example.petconnect.service.PetService;
import com.example.petconnect.utils.CommonResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.security.access.prepost.PreAuthorize;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class PetController {

    private final PetService petService;


    // CREATE PET
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Idempotent
    public ResponseEntity<CommonResponse<PetResponseDto>> createPet(
            @Valid @ModelAttribute PetRequestDto requestDto) {

        Long userId = SecurityUtils.getCurrentUserId();

        PetResponseDto response =
                petService.createPet(requestDto, userId);

        return ResponseEntity.ok(
                new CommonResponse<>(
                        false,
                        "Pet reported successfully",
                        response
                )
        );
    }


    // GET ALL PETS
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping
    public ResponseEntity<CommonResponse<List<PetResponseDto>>> getAllPets() {

        return ResponseEntity.ok(
                new CommonResponse<>(
                        false,
                        "Pets fetched successfully",
                        petService.getAllPets()
                )
        );
    }


    // GET PET BY ID
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<CommonResponse<PetResponseDto>> getPetById(
            @PathVariable Long id) {

        PetResponseDto response = petService.getPetById(id);

        return ResponseEntity.ok(
                new CommonResponse<>(
                        false,
                        "Pet fetched successfully",
                        response
                )
        );
    }


    // UPDATE PET
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @PatchMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<CommonResponse<PetResponseDto>> updatePet(
            @PathVariable Long id,
            @Valid @ModelAttribute PetRequestDto requestDto) {

        Long userId = SecurityUtils.getCurrentUserId();

        PetResponseDto response =
                petService.updatePet(id, requestDto, userId);

        return ResponseEntity.ok(
                new CommonResponse<>(
                        false,
                        "Pet updated successfully",
                        response
                )
        );
    }


    // DELETE OWN PET
    @PreAuthorize("hasRole('USER')")
    @DeleteMapping("/{id}/my")
    public ResponseEntity<CommonResponse<Object>> deleteMyPet(
            @PathVariable Long id) {

        Long userId = SecurityUtils.getCurrentUserId();

        petService.deleteMyPet(id, userId);

        return ResponseEntity.ok(
                new CommonResponse<>(
                        false,
                        "Your pet deleted successfully",
                        null
                )
        );
    }


    // ADMIN DELETE
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<CommonResponse<Object>> deletePetByAdmin(
            @PathVariable Long id) {

        petService.deletePetByAdmin(id);

        return ResponseEntity.ok(
                new CommonResponse<>(
                        false,
                        "Pet deleted by admin",
                        null
                )
        );
    }


    // PET IMAGE
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> getPetImage(@PathVariable Long id) {

        Pet pet = petService.getPetEntity(id);

        return ResponseEntity
                .ok()
                .header("Content-Type", "image/jpeg")
                .body(pet.getImage());
    }


    // LOST PETS
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/lost")
    public ResponseEntity<CommonResponse<List<PetResponseDto>>> getLostPets() {

        return ResponseEntity.ok(
                new CommonResponse<>(
                        false,
                        "Lost pets fetched successfully",
                        petService.getLostPets()
                )
        );
    }
}