package com.br.ifba.onibus.pontodeparada.controller;

import com.br.ifba.onibus.pontodeparada.dto.PontoDeParadaDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

public interface PontoDeParadaControllerInterface {

    ResponseEntity<PontoDeParadaDto> cadastrarPontoDeParada(PontoDeParadaDto dto);

    ResponseEntity<Page<PontoDeParadaDto>> listarPontoDeParada(Pageable pageable);

    ResponseEntity<Void> deletarPontoDeParada(Long id);

    ResponseEntity<PontoDeParadaDto> editarPontoDeParada(Long id, PontoDeParadaDto dto);
}