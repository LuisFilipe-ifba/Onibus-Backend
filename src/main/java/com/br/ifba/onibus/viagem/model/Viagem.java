package com.br.ifba.onibus.viagem.model;

import com.br.ifba.onibus.infrastructure.model.PersistenceEntity;
import com.br.ifba.onibus.rota.model.Rota;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "viagens",
        uniqueConstraints = @UniqueConstraint(columnNames = {"rota_id", "data", "tipo"}))
@Getter
@Setter
@NoArgsConstructor
public class Viagem extends PersistenceEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "rota_id", nullable = false)
    private Rota rota;

    @Column(nullable = false)
    private LocalDate data;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoViagem tipo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusViagem status;
}