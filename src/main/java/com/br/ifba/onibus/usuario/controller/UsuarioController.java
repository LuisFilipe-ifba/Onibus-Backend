package com.br.ifba.onibus.usuario.controller;

import com.br.ifba.onibus.infrastructure.mapper.ObjectMapperUtil;
import com.br.ifba.onibus.usuario.dto.UsuarioRequestDto;
import com.br.ifba.onibus.usuario.dto.UsuarioResponseDto;
import com.br.ifba.onibus.usuario.model.Usuario;
import com.br.ifba.onibus.usuario.service.UsuarioServiceInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController implements UsuarioControllerInterface {

    private final UsuarioServiceInterface usuarioService;
    private final ObjectMapperUtil mapper;

    @Override
    @PostMapping
    public ResponseEntity<UsuarioResponseDto> cadastrarUsuario(@RequestBody @Valid UsuarioRequestDto dto) {
        Usuario usuario = mapper.map(dto, Usuario.class);
        Usuario salvo = usuarioService.cadastrarUsuario(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.map(salvo, UsuarioResponseDto.class));
    }

    @Override
    @GetMapping
    public ResponseEntity<List<UsuarioResponseDto>> listarUsuario() {
        return ResponseEntity.ok(mapper.mapAll(usuarioService.listarUsuario(), UsuarioResponseDto.class));
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuario(@PathVariable Long id) {
        usuarioService.deletarUsuario(id);
        return ResponseEntity.noContent().build();
    }
}