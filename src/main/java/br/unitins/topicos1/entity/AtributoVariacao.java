package br.unitins.topicos1.entity;

import br.unitins.topicos1.model.TipoViseira;
import br.unitins.topicos1.model.Tamanho;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class AtributoVariacao {

    @Column(name = "tamanho")
    public Tamanho tamanho;

    @Column(name = "cor")
    public String cor;

    @Column(name = "tipo_viseira")
    public TipoViseira tipoViseira;
}
