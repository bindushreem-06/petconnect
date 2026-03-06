package com.example.petconnect.data.repository;

import com.example.petconnect.data.entity.PetSighting;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PetSightingRepository extends JpaRepository<PetSighting, Long> {

    List<PetSighting> findByPetId(Long petId);

    List<PetSighting> findByFinderId(Long finderId);

    List<PetSighting> findByPetIdOrderByCreatedAtDesc(Long petId);
}