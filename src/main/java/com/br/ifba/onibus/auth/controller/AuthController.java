package com.br.ifba.onibus.auth.controller;

import com.br.ifba.onibus.auth.dto.LoginRequestDto;
import com.br.ifba.onibus.auth.dto.LoginResponseDto;
import com.br.ifba.onibus.auth.dto.RegistroRequestDto;
import com.br.ifba.onibus.auth.service.AuthServiceInterface;
import com.br.ifba.onibus.infrastructure.mapper.ObjectMapperUtil;
import com.br.ifba.onibus.usuario.dto.UsuarioResponseDto;
import com.br.ifba.onibus.usuario.model.TipoUsuario;
import com.br.ifba.onibus.usuario.model.Usuario;
import com.br.ifba.onibus.usuario.service.UsuarioServiceInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController implements AuthControllerInterface {

    private final AuthServiceInterface authService;
    private final UsuarioServiceInterface usuarioService;
    private final ObjectMapperUtil mapper;

    @Override
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody @Valid LoginRequestDto dto) {
        return ResponseEntity.ok(authService.login(dto));
    }

    @Override
    @PostMapping("/register")
    public ResponseEntity<UsuarioResponseDto> registrar(
            @RequestBody @Valid RegistroRequestDto dto) {

        Usuario usuario = new Usuario();
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setSenha(dto.getSenha());
        usuario.setCpf(dto.getCpf());
        usuario.setTelefone(dto.getTelefone());
        usuario.setTipoUsuario(TipoUsuario.ALUNO);   // cadastro público é sempre ALUNO

        Usuario salvo = usuarioService.cadastrarUsuario(usuario);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapper.map(salvo, UsuarioResponseDto.class));
    }
}