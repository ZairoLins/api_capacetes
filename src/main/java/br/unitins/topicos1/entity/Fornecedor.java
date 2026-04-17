package br.unitins.topicos1.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "fornecedor")
public class Fornecedor extends PanacheEntity {
    public String nome;
    public String cnpj;
    public String email;
}
