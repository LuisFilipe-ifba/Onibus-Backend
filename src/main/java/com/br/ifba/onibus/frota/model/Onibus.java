package com.br.ifba.onibus.frota.model;

import com.br.ifba.onibus.infrastructure.model.PersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "onibus")
@Getter
@Setter
@NoArgsConstructor
public class Onibus extends PersistenceEntity {

    @Column(nullable = false, unique = true, length = 7)
    private String placa;

    @Column(nullable = false)
    private String modelo;

    @Column(nullable = false)
    private int capacidade;

    @Column(nullable = false)
    private int ano;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusOnibus status;
}