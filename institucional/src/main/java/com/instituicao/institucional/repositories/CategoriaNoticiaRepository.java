package com.instituicao.institucional.repositories;

import com.instituicao.institucional.models.CategoriaNoticia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoriaNoticiaRepository extends JpaRepository<CategoriaNoticia, Long> {
    Optional<CategoriaNoticia> findBySlug(String slug);
    boolean existsBySlug(String slug);
}
