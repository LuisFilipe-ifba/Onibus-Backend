package com.br.ifba.onibus.usuario.controller;

import com.br.ifba.onibus.usuario.model.Usuario;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface UsuarioControllerInterface {

    ResponseEntity<Usuario> cadastrarUsuario(Usuario usuario);

    ResponseEntity<List<Usuario>> listarUsuario();

    ResponseEntity<Void> deletarUsuario(Long id);
}