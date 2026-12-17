package com.br.ifba.onibus.rota.model;

import com.br.ifba.onibus.frota.model.Onibus;
import com.br.ifba.onibus.infrastructure.model.PersistenceEntity;
import com.br.ifba.onibus.usuario.model.Usuario;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "rotas")
@Getter
@Setter
@NoArgsConstructor
public class Rota extends PersistenceEntity {

    @Column(nullable = false)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Turno turno;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "onibus_id", nullable = false)
    private Onibus onibus;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "motorista_id", nullable = false)
    private Usuario motorista;
}