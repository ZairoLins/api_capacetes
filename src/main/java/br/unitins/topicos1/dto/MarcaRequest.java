package br.unitins.topicos1.dto;

import jakarta.validation.constraints.NotBlank;

public class MarcaRequest {
    @NotBlank
    public String nome;

    @NotBlank
    public String paisOrigem;
}
