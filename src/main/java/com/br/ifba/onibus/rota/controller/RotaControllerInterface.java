package com.br.ifba.onibus.rota.controller;

import com.br.ifba.onibus.rota.dto.RotaRequestDto;
import com.br.ifba.onibus.rota.dto.RotaResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

public interface RotaControllerInterface {

    ResponseEntity<RotaResponseDto> cadastrarRota(RotaRequestDto dto);

    ResponseEntity<Page<RotaResponseDto>> listarRota(Pageable pageable);

    ResponseEntity<Void> deletarRota(Long id);

    ResponseEntity<RotaResponseDto> editarRota(Long id, RotaRequestDto dto);
}