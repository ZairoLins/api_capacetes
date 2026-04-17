package br.unitins.topicos1.dto;

import br.unitins.topicos1.model.TipoViseira;
import br.unitins.topicos1.model.Tamanho;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AtributoVariacaoRequest {
    @NotNull
    public Tamanho tamanho;

    @NotBlank
    public String cor;

    @NotNull
    public TipoViseira tipoViseira;
}
