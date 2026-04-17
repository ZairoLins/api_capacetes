package br.unitins.topicos1.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class FornecedorRequest {
    @NotBlank
    public String nome;

    @NotBlank
    public String cnpj;

    @NotBlank
    @Email
    public String email;
}
