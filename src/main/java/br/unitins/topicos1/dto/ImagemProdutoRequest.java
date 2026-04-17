package br.unitins.topicos1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ImagemProdutoRequest {
    @NotBlank
    public String url;

    @NotNull
    public Boolean principal;
}
