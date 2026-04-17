package br.unitins.topicos1.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "imagem_produto")
public class ImagemProduto extends PanacheEntity {
    public String url;
    public Boolean principal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    public Capacete capacete;
}
