package com.example.petconnect.data.repository;

import com.example.petconnect.data.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PetRepository extends JpaRepository<Pet, Long> {

    List<Pet> findByStatus(String status);

}