package com.instituicao.institucional.repositories;

import com.instituicao.institucional.models.Inscricao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InscricaoRepository extends JpaRepository<Inscricao, Long> {
    Optional<Inscricao> findByNumeroInscricao(String numeroInscricao);

    List<Inscricao> findByUsuarioId(Long usuarioId);
    List<Inscricao> findByProcessoSeletivoId(Long processoSeletivoId);
    List<Inscricao> findByStatus(String status);
    Optional<Inscricao> findByProcessoSeletivoIdAndByUsuarioId(Long processoSeletivoId, Long usuarioId);

    boolean existsByProcessoSeletivoIdAndUsuarioId(Long processoSeletivoId, Long usuarioId);

    @Query("SELECT COUNT(i) FROM Inscricao i WHERE i.processoSeletivo.id = :processoId")
    Long contarInscricoesPorProcesso(Long processoId);

    @Query("SELECT i FROM Inscricao i WHERE i.processoSeletivo.id = :processoId" + "AND i.status = 'APROVADO' ORDER BY i.classificacao ASC")
    List<Inscricao> findByAprovadosOrdenados(Long processoId);

    @Query("SELECT i FROM Inscricao i WHERE i.pagamentoConfirmado = false " +
            "AND i.status = 'PENDENTE'")
    List<Inscricao> findPagamentosPendentes();
}
