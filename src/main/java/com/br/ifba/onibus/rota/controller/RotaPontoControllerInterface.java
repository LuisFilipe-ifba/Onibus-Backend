package com.br.ifba.onibus.rota.controller;

import com.br.ifba.onibus.rota.dto.RotaPontoRequestDto;
import com.br.ifba.onibus.rota.dto.RotaPontoResponseDto;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface RotaPontoControllerInterface {

    ResponseEntity<RotaPontoResponseDto> cadastrarRotaPonto(Long rotaId, RotaPontoRequestDto dto);

    ResponseEntity<List<RotaPontoResponseDto>> listarRotaPonto(Long rotaId);

    ResponseEntity<Void> deletarRotaPonto(Long rotaId, Long id);

    ResponseEntity<RotaPontoResponseDto> editarRotaPonto(Long rotaId, Long id,
                                                         RotaPontoRequestDto dto);
}