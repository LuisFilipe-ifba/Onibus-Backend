package com.br.ifba.onibus.pontodeparada.controller;

import com.br.ifba.onibus.pontodeparada.dto.PontoDeParadaDto;
import com.br.ifba.onibus.pontodeparada.dto.PontoDeParadaResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

public interface PontoDeParadaControllerInterface {

    ResponseEntity<PontoDeParadaResponseDto> cadastrarPontoDeParada(PontoDeParadaDto dto);

    ResponseEntity<Page<PontoDeParadaResponseDto>> listarPontoDeParada(Pageable pageable);

    ResponseEntity<Void> deletarPontoDeParada(Long id);

    ResponseEntity<PontoDeParadaResponseDto> editarPontoDeParada(Long id, PontoDeParadaDto dto);
}