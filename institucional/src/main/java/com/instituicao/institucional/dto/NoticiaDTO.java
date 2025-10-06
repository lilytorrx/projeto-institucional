package com.instituicao.institucional.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;

@Data
public class NoticiaDTO {
    @NotBlank(message = "Título é obrigatório!")
    @Size(max = 255)
    private String titulo;

    @NotBlank(message = "Slug é obrigatório!")
    private String slug;

    private String resumo;

    @NotBlank(message = "Conteúdo é obrigatório!")
    private String conteudo;

    private String imagemDestaque;

    private Long autorId;

    private Boolean publicada = false;

    private Set<Long> categoriasId;
}
