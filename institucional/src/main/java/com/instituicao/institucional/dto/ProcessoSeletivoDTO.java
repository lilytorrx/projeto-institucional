package com.instituicao.institucional.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ProcessoSeletivoDTO {
    @NotBlank(message = "Título é obrigatório!")
    private String titulo;

    @NotBlank(message = "Slug é obrigatório!")
    private String slug;

    @NotBlank(message = "Descrição é obrigatória!")
    private String descricao;

    private String tipo;
    private String curso;
    private String turno;
    private String nivel;
    private String modalidade;
    private String semestre;

    @Min(value = 1, message = "Deve ter pelo menos 1 vaga.")
    private Integer vagas;

    private BigDecimal valorInscricao;
    private String requisitos;
    private String editalUrl;

    @NotNull(message = "Data de início é obrigatória!")
    private LocalDateTime dataInicioInscricoes;

    @NotNull(message = "Data de fim é obrigatória!")
    private LocalDateTime dataFimInscricoes;

    private String localProva;
    private LocalDate dataProva;
}
