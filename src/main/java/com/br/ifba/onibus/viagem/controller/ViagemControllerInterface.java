package com.br.ifba.onibus.viagem.controller;

import com.br.ifba.onibus.viagem.dto.ViagemRequestDto;
import com.br.ifba.onibus.viagem.dto.ViagemResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;

public interface ViagemControllerInterface {

    ResponseEntity<ViagemResponseDto> cadastrarViagem(ViagemRequestDto dto);

    ResponseEntity<Page<ViagemResponseDto>> listarViagem(LocalDate data, Pageable pageable);

    ResponseEntity<Void> deletarViagem(Long id);

    ResponseEntity<ViagemResponseDto> editarViagem(Long id, ViagemRequestDto dto);

    ResponseEntity<ViagemResponseDto> iniciarViagem(Long id);

    ResponseEntity<ViagemResponseDto> concluirViagem(Long id);

    ResponseEntity<ViagemResponseDto> cancelarViagem(Long id);
}