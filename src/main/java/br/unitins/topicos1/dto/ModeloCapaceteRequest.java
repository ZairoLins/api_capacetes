package br.unitins.topicos1.dto;

import jakarta.validation.constraints.NotBlank;

public class ModeloCapaceteRequest {
    @NotBlank
    public String nome;
}
