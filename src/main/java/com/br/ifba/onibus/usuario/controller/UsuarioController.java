package com.br.ifba.onibus.usuario.controller;

import com.br.ifba.onibus.infrastructure.mapper.ObjectMapperUtil;
import com.br.ifba.onibus.usuario.dto.UsuarioPerfilDto;
import com.br.ifba.onibus.usuario.dto.UsuarioRequestDto;
import com.br.ifba.onibus.usuario.dto.UsuarioResponseDto;
import com.br.ifba.onibus.usuario.model.Usuario;
import com.br.ifba.onibus.usuario.service.UsuarioServiceInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;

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
    public ResponseEntity<Page<UsuarioResponseDto>> listarUsuario(
            @PageableDefault(size = 5, sort = "nome") Pageable pageable,
            @RequestParam(required = false) String nome) {
        Page<Usuario> usuarios = nome == null || nome.isBlank()
                ? usuarioService.listarUsuario(pageable)
                : usuarioService.buscarPorNome(nome, pageable);

        Page<UsuarioResponseDto> pagina = usuarios
                .map(usuario -> mapper.map(usuario, UsuarioResponseDto.class));

        return ResponseEntity.ok(pagina);
    }

    @Override
    @GetMapping("/me")
    public ResponseEntity<UsuarioPerfilDto> meuPerfil(
            @AuthenticationPrincipal Jwt jwt) {
        Long usuarioId;
        try {
            usuarioId = Long.valueOf(jwt.getSubject());
        } catch (NumberFormatException | NullPointerException ex) {
            throw new BadCredentialsException("Token inválido.");
        }

        Usuario usuario = usuarioService.buscarPorId(usuarioId);
        return ResponseEntity.ok(mapper.map(usuario, UsuarioPerfilDto.class));
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuario(@PathVariable Long id) {
        usuarioService.deletarUsuario(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponseDto> editarUsuario(
            @PathVariable Long id,
            @RequestBody @Valid UsuarioRequestDto dto) {

        Usuario dados = mapper.map(dto, Usuario.class);
        Usuario atualizado = usuarioService.editarUsuario(id, dados);

        return ResponseEntity.ok(mapper.map(atualizado, UsuarioResponseDto.class));
    }
}