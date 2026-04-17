package br.unitins.topicos1.dto;

import br.unitins.topicos1.model.Modalidade;
import br.unitins.topicos1.model.TipoCapacete;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;

public class CapaceteRequest {
    @NotBlank
    public String nome;

    @NotBlank
    public String descricao;

    @NotNull
    public Double peso;

    @NotBlank
    public String homologacaoInmetro;

    @NotNull
    public Modalidade modalidade;

    @NotNull
    public TipoCapacete tipo;

    @NotNull
    public Long modeloId;

    @NotNull
    public Long marcaId;

    @NotNull
    public Long fornecedorId;

    @Valid
    @Size(min = 1)
    public List<VariacaoCapaceteRequest> variacoes = new ArrayList<>();

    @Valid
    public List<ImagemProdutoRequest> imagens = new ArrayList<>();
}
