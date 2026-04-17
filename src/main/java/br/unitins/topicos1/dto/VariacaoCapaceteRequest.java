package br.unitins.topicos1.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class VariacaoCapaceteRequest {
    @NotBlank
    public String sku;

    @NotNull
    @Min(0)
    public Double preco;

    @NotNull
    @Min(0)
    public Integer estoque;

    @NotNull
    @Valid
    public AtributoVariacaoRequest atributoVariacao;
}
