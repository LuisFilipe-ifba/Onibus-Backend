package com.br.ifba.onibus.usuario.service;

import com.br.ifba.onibus.usuario.model.Usuario;

import java.util.List;

public interface UsuarioServiceInterface {

    Usuario cadastrarUsuario(Usuario usuario);

    List<Usuario> listarUsuario();

    void deletarUsuario(Long id);
}