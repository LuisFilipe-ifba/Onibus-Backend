package com.br.ifba.onibus.auth.dto;

import com.br.ifba.onibus.usuario.model.TipoUsuario;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponseDto {

    private String token;
    private String tipoToken;      // "Bearer"
    private String nome;
    private TipoUsuario tipoUsuario;
}