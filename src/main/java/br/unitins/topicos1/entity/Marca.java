package br.unitins.topicos1.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "marca")
public class Marca extends PanacheEntity {
    public String nome;
    public String paisOrigem;
}
