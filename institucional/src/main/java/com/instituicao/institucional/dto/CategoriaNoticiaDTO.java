package com.instituicao.institucional.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CategoriaNoticiaDTO {
    @NotBlank(message = "Nome é obrigatório!")
    @Size(max = 100)
    private String nomeCategoria;

    @NotBlank(message = "Slug é obrigatório")
    @Size(max = 100)
    private String slug;

    private String descricao;
}
