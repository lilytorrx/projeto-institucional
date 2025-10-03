package com.instituicao.institucional.models;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "inscricoes",
        uniqueConstraints = @UniqueConstraint(columnNames = {"processo_seletivo_id", "usuario_id"}))
@Data
public class Inscricao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @ManyToOne
    @JoinColumn(name = "processo_seletivo_id", nullable = false)
    private ProcessoSeletivo processoSeletivo;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private User usuario;

    @Column(name = "nome_completo", nullable = false)
    private String nomeCompleto;

    @Column(length = 14, nullable = false)
    private String cpf;

    @Column(name = "data_nascimento", nullable = false)
    private LocalDateTime dataNascimento;

    @Column(length = 20)
    private String sexo;

    @Column(name = "estado_civil", length = 50)
    private String estadoCivil;

    private String endereco;

    @Column(length = 10)
    private String numero;

    @Column(length = 100)
    private String complemento;

    @Column(length = 2)
    private String estado;

    @Column(length = 20)
    private String telefone;

    @Column(length = 20)
    private String celular;

    @Column(name = "email_contato")
    private String emailContato;

    @Column(name = "nome_escola")
    private String nomeEscola;

    @Column(name = "ano_conclusao")
    private Integer anoConclusao;

    @Column(name = "tipo_escola", length = 50)
    private String tipoEscola;

    @Column(name = "historico_escolar_url", length = 500)
    private String historicoEscolarUrl;

    @Column(name = "documento_identidade_url", length = 500)
    private String documentoIdentidadeUrl;

    @Column(name = "numero_inscricao", unique = true, length = 50)
    private String numeroInscricao;

    @Column(name = "forma_pagamento", length = 50)
    private String formaPagamento;

    @Column(name = "comprovante_residencia_url", length = 500)
    private String comprovanteResidenciaUrl;

    @Column(name = "foto_url", length = 500)
    private String fotoUrl;

    @Column(name = "comprovante_pagamento_url", length = 500)
    private String comprovantePagamentoUrl;

    @Column(name = "pagamento_confirmado")
    private Boolean pagamentoConfirmado = false;

    @Column(length = 50)
    private String status = "PENDENTE";

    @Column(name = "nota_fiscal", precision = 5, scale = 2)
    private BigDecimal notaFiscal;

    private Integer classificacao;

    @Column(columnDefinition = "TEXT")
    private String observacoes;


    @Column(name = "data_inscricao", updatable = false)
    private LocalDateTime dataInscricao;

    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;

    @PrePersist
    protected void onCreate() {
        dataInscricao = LocalDateTime.now();
        dataAtualizacao = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        dataAtualizacao = LocalDateTime.now();
    }

}
