package com.example.petconnect.controller;

import com.example.petconnect.data.dto.PetSightingRequestDto;
import com.example.petconnect.data.dto.PetSightingResponseDto;
import com.example.petconnect.data.entity.PetSighting;
import com.example.petconnect.security.SecurityUtils;
import com.example.petconnect.service.PetSightingService;
import com.example.petconnect.utils.CommonResponse;

import lombok.RequiredArgsConstructor;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sightings")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class PetSightingController {

    private final PetSightingService petSightingService;


    // REPORT SIGHTING
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @PostMapping(value = "/{petId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<CommonResponse<PetSightingResponseDto>> reportSighting(
            @PathVariable Long petId,
            @ModelAttribute PetSightingRequestDto requestDto) {

        Long userId = SecurityUtils.getCurrentUserId();

        PetSightingResponseDto response =
                petSightingService.reportSighting(petId, requestDto, userId);

        return ResponseEntity.ok(
                new CommonResponse<>(
                        false,
                        "Sighting reported successfully",
                        response
                )
        );
    }


    // GET ALL SIGHTINGS FOR A PET
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/{petId}")
    public ResponseEntity<CommonResponse<List<PetSightingResponseDto>>> getSightings(
            @PathVariable Long petId) {

        List<PetSightingResponseDto> sightings =
                petSightingService.getSightingsByPet(petId);

        return ResponseEntity.ok(
                new CommonResponse<>(
                        false,
                        "Sightings fetched successfully",
                        sightings
                )
        );
    }


    // GET SIGHTING IMAGE
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> getSightingImage(@PathVariable Long id) {

        PetSighting sighting = petSightingService.getSightingEntity(id);

        if (sighting.getImage() == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity
                .ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(sighting.getImage());
    }
}