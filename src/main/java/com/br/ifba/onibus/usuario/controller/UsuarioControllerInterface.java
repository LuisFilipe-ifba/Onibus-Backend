package com.br.ifba.onibus.usuario.controller;

import com.br.ifba.onibus.usuario.dto.UsuarioRequestDto;
import com.br.ifba.onibus.usuario.dto.UsuarioResponseDto;
import com.br.ifba.onibus.usuario.model.Usuario;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface UsuarioControllerInterface {

    ResponseEntity<UsuarioResponseDto> cadastrarUsuario(UsuarioRequestDto dto);

    ResponseEntity<List<UsuarioResponseDto>> listarUsuario();

    ResponseEntity<Void> deletarUsuario(Long id);
}