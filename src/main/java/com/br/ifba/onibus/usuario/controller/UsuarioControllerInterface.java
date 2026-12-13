package com.br.ifba.onibus.usuario.controller;

import com.br.ifba.onibus.usuario.dto.UsuarioRequestDto;
import com.br.ifba.onibus.usuario.dto.UsuarioResponseDto;
import com.br.ifba.onibus.usuario.model.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface UsuarioControllerInterface {

    ResponseEntity<UsuarioResponseDto> cadastrarUsuario(UsuarioRequestDto dto);

    ResponseEntity<Page<UsuarioResponseDto>> listarUsuario(Pageable pageable);

    ResponseEntity<Void> deletarUsuario(Long id);

    ResponseEntity<UsuarioResponseDto> editarUsuario(Long id, UsuarioRequestDto dto);
}