package com.example.bibliotheque_api.repository;

import com.example.bibliotheque_api.models.Avis;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AvisRepository extends JpaRepository<Avis, Long> {

}