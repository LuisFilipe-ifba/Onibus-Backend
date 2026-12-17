package com.br.ifba.onibus.usuario.service;

import com.br.ifba.onibus.usuario.model.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UsuarioServiceInterface {

    Usuario cadastrarUsuario(Usuario usuario);

    Page<Usuario> listarUsuario(Pageable pageable);

    Page<Usuario> buscarPorNome(String nome, Pageable pageable);

    Usuario buscarPorId(Long id);

    void deletarUsuario(Long id);

    Usuario editarUsuario(Long id, Usuario dados);
}