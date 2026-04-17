package br.unitins.topicos1.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "variacao_capacete")
public class VariacaoCapacete extends PanacheEntity {
    public String sku;
    public Double preco;
    public Integer estoque;

    @Embedded
    public AtributoVariacao atributoVariacao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    public Capacete capacete;
}
