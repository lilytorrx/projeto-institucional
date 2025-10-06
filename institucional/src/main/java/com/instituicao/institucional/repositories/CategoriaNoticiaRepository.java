package com.instituicao.institucional.repositories;

import com.instituicao.institucional.models.CategoriaNoticia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoriaNoticiaRepository extends JpaRepository<CategoriaNoticia, Long> {
    Optional<CategoriaNoticia> findBySlug(String slug);
    boolean existsBySlug(String slug);
}
