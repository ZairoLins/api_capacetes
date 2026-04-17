package br.unitins.topicos1.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "modelo_capacete")
public class ModeloCapacete extends PanacheEntity {
    public String nome;
}
