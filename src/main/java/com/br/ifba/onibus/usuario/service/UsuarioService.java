package com.br.ifba.onibus.usuario.service;

import com.br.ifba.onibus.infrastructure.exception.BusinessException;
import com.br.ifba.onibus.usuario.model.Usuario;
import com.br.ifba.onibus.usuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService implements UsuarioServiceInterface {

    private final UsuarioRepository usuarioRepository;

    @Override
    public Usuario cadastrarUsuario(@NonNull Usuario usuario) {
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new BusinessException("Já existe um usuário com este e-mail.");
        }
        return usuarioRepository.save(usuario);
    }

    @Override
    public List<Usuario> listarUsuario() {
        return usuarioRepository.findAll();
    }

    @Override
    public void deletarUsuario(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new BusinessException("Usuário não encontrado com id: " + id);
        }
        usuarioRepository.deleteById(id);
    }
}