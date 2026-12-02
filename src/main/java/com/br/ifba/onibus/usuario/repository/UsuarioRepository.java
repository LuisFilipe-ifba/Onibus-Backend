package com.br.ifba.onibus.usuario.repository;

import com.br.ifba.onibus.usuario.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    boolean existsByEmail(String email);// para verificar se o email já existe no banco de dados

}