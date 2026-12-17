package com.br.ifba.onibus.usuario.dto;

import com.br.ifba.onibus.usuario.model.TipoUsuario;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioPerfilDto {

    private String nome;
    private String email;
    private String cpf;
    private String telefone;
    private TipoUsuario tipoUsuario;
}