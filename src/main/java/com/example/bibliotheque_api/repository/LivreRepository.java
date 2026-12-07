package com.example.bibliotheque_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.bibliotheque_api.models.Livre;

public interface LivreRepository extends JpaRepository<Livre, Long> {
    
@Query("""
    SELECT l FROM Livre l
    LEFT JOIN FETCH l.fiche
""")
List<Livre> findAllWithFiches();

}
