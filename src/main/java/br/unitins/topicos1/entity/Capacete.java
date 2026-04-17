package br.unitins.topicos1.entity;

import br.unitins.topicos1.model.Modalidade;
import br.unitins.topicos1.model.TipoCapacete;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "capacete")
public class Capacete extends PanacheEntity {
    public String nome;
    public String descricao;
    public Double peso;
    public String homologacaoInmetro;
    public Modalidade modalidade;
    public TipoCapacete tipo;

    @ManyToOne(fetch = FetchType.LAZY)
    public ModeloCapacete modelo;

    @ManyToOne(fetch = FetchType.LAZY)
    public Marca marca;

    @ManyToOne(fetch = FetchType.LAZY)
    public Fornecedor fornecedor;

    @OneToMany(mappedBy = "capacete", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    public List<VariacaoCapacete> variacoes = new ArrayList<>();

    @OneToMany(mappedBy = "capacete", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    public List<ImagemProduto> imagens = new ArrayList<>();
}
