package com.instituicao.institucional.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;

@Data
public class InscricaoDTO {
    @NotNull(message="ID do processo seletivo é obrigatório!")
    private Long processoSeletivoId;

    @NotNull(message = "ID do usuário é obrigatório!")
    private Long usuarioId;

    @NotNull(message = "Nome completo do usuário é obrigatório!")
    private String nomeCompleto;

    @NotBlank(message = "CPF é obrigatório")
    @Pattern(regexp = "\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}", message = "CPF inválido")
    private String cpf;

    private String rg;

    @NotNull(message = "Data de nascimento é obrigatória")
    private LocalDate dataNascimento;

    private String sexo;
    private String estadoCivil;

    private String cep;
    private String endereco;
    private String numero;
    private String complemento;
    private String bairro;
    private String cidade;
    private String estado;

    @NotBlank(message = "Telefone é obrigatório!")
    private String telefone;

    private String celular;

    @Email(message = "E-mail é obrigatório!")
    private String email;

    private String nomeEscola;
    private Integer anoConclusao;
    private String tipoEscola;

    private String historicoEscolarUrl;
    private String documentoIdentidadeUrl;
    private String comprovanteResidenciaUrl;
    private String fotoUrl;

    private String formaPagamento;
}
