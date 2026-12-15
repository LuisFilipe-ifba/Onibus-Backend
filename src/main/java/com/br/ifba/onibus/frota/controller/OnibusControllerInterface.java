package com.br.ifba.onibus.frota.controller;

import com.br.ifba.onibus.frota.dto.OnibusRequestDto;
import com.br.ifba.onibus.frota.dto.OnibusResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

public interface OnibusControllerInterface {

    ResponseEntity<OnibusResponseDto> cadastrarOnibus(OnibusRequestDto dto);

    ResponseEntity<Page<OnibusResponseDto>> listarOnibus(Pageable pageable);

    ResponseEntity<Void> deletarOnibus(Long id);

    ResponseEntity<OnibusResponseDto> editarOnibus(Long id, OnibusRequestDto dto);
}