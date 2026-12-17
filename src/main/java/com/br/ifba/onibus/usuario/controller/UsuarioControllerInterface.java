package com.br.ifba.onibus.usuario.controller;

import com.br.ifba.onibus.usuario.dto.UsuarioPerfilDto;
import com.br.ifba.onibus.usuario.dto.UsuarioRequestDto;
import com.br.ifba.onibus.usuario.dto.UsuarioResponseDto;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

public interface UsuarioControllerInterface {

    ResponseEntity<UsuarioResponseDto> cadastrarUsuario(UsuarioRequestDto dto);

    ResponseEntity<Page<UsuarioResponseDto>> listarUsuario(Pageable pageable, String nome);

    ResponseEntity<UsuarioPerfilDto> meuPerfil(Jwt jwt);

    ResponseEntity<Void> deletarUsuario(Long id);

    ResponseEntity<UsuarioResponseDto> editarUsuario(Long id, UsuarioRequestDto dto);
}