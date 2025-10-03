package com.instituicao.institucional.models;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "processos_seletivos")
public class ProcessoSeletivo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false, unique = true)
    private String slug;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String descricao;

    @Column(length = 50)
    private String tipo;

    @Column(length = 100)
    private String curso;

    @Column(length = 50)
    private String turno;

    @Column(length = 50)
    private String nivel;

    @Column(length = 50)
    private String modalidade;

    @Column(length = 20)
    private String semestre;

    private Integer vagas = 1;

    @Column(name = "valor_inscricao", precision = 10, scale = 2)
    private BigDecimal valorInscricao;

    @Column(columnDefinition = "TEXT")
    private String requisitos;

    @Column(name = "edital_url", length = 500)
    private String editalUrl;

    @Column(name = "data_incio_inscricoes", nullable = false)
    private LocalDateTime dataInicio;

    @Column(name = "data_fim_inscricoes", nullable = false)
    private LocalDateTime dataFim;

    @Column(name = "data_prova")
    private LocalDateTime dataProva;

    @Column(name = "local_prova")
    private String localProva;

    private Boolean ativo = true;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
