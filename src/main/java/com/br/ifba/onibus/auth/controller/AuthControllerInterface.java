package com.br.ifba.onibus.auth.controller;

import com.br.ifba.onibus.auth.dto.LoginRequestDto;
import com.br.ifba.onibus.auth.dto.LoginResponseDto;
import com.br.ifba.onibus.auth.dto.RegistroRequestDto;
import com.br.ifba.onibus.usuario.dto.UsuarioResponseDto;
import org.springframework.http.ResponseEntity;

public interface AuthControllerInterface {

    ResponseEntity<LoginResponseDto> login(LoginRequestDto dto);

    ResponseEntity<UsuarioResponseDto> registrar(RegistroRequestDto dto);
}