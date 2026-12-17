package com.br.ifba.onibus.rota.model;

import com.br.ifba.onibus.infrastructure.model.PersistenceEntity;
import com.br.ifba.onibus.pontodeparada.model.PontoDeParada;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

@Entity
@Table(name = "rota_pontos",
        uniqueConstraints = @UniqueConstraint(columnNames = {"rota_id", "ordem"}))
@Getter
@Setter
@NoArgsConstructor
public class RotaPonto extends PersistenceEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "rota_id", nullable = false)
    private Rota rota;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ponto_id", nullable = false)
    private PontoDeParada ponto;

    @Column(nullable = false)
    private int ordem;

    @Column(name = "horario_previsto", nullable = false)
    private LocalTime horarioPrevisto;
}