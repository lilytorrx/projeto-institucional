package com.instituicao.institucional.repositories;

import com.instituicao.institucional.models.Noticia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NoticiaRepository extends JpaRepository<Noticia, Long> {
    Optional<Noticia> findBySlug(String slug);

    List<Noticia> findByPublicadaTrue();

    List<Noticia> findByAutorId(Long autorId);

    @Query("SELECT n FROM Noticia n WHERE n.publicada = true ORDER BY n.dataPublicacao DESC")
    List<Noticia> findPublicadasOrderByDataDesc();

    @Query("SELECT n FROM Noticia n JOIN n.categorias c WHERE c.id = :categoriaId AND n.publicada = true")
    List<Noticia> findByCategoria(Long categoriaId);
}
