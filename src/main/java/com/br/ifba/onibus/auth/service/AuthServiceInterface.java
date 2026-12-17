package com.br.ifba.onibus.auth.service;

import com.br.ifba.onibus.auth.dto.LoginRequestDto;
import com.br.ifba.onibus.auth.dto.LoginResponseDto;

public interface AuthServiceInterface {

    LoginResponseDto login(LoginRequestDto dto);
}