package br.unitins.topicos1.dto;

import br.unitins.topicos1.model.Modalidade;
import br.unitins.topicos1.model.TipoCapacete;

import java.util.ArrayList;
import java.util.List;

public class CapaceteResponse {
    public Long id;
    public String nome;
    public String descricao;
    public Double peso;
    public String homologacaoInmetro;
    public Modalidade modalidade;
    public TipoCapacete tipo;
    public ModeloCapaceteResponse modelo;
    public MarcaResponse marca;
    public FornecedorResponse fornecedor;
    public List<VariacaoCapaceteResponse> variacoes = new ArrayList<>();
    public List<ImagemProdutoResponse> imagens = new ArrayList<>();
}
