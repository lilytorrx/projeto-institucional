package com.instituicao.institucional.repositories;

import com.instituicao.institucional.models.ProcessoSeletivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProcessoSeletivoRepository extends JpaRepository<ProcessoSeletivo, Long> {
    Optional<ProcessoSeletivo> findBySlug(String slug);

    List<ProcessoSeletivo> findByAtivoTrue();

    List<ProcessoSeletivo> findByCurso(String curso);

    List<ProcessoSeletivo> findByNivel(String nivel);

    @Query("SELECT p FROM ProcessoSeletivo p WHERE p.dataInicioInscricoes >= :inicio " + "AND p.dataFimInscricoes <= :fim")
    List<ProcessoSeletivo> findByPeriodo(LocalDate inicio, LocalDate fim);

    List<ProcessoSeletivo> findBySemestre(String semestre);


}
