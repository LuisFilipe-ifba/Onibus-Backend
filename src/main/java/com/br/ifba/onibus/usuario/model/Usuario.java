package com.br.ifba.onibus.usuario.model;

import com.br.ifba.onibus.infrastructure.model.PersistenceEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
public class Usuario extends PersistenceEntity {

    private String nome;

    private String email;

    private String senha;

    private String cpf;
}