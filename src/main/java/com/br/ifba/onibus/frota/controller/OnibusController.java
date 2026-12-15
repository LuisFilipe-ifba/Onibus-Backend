package com.br.ifba.onibus.frota.controller;

import com.br.ifba.onibus.frota.dto.OnibusRequestDto;
import com.br.ifba.onibus.frota.dto.OnibusResponseDto;
import com.br.ifba.onibus.frota.model.Onibus;
import com.br.ifba.onibus.frota.service.OnibusServiceInterface;
import com.br.ifba.onibus.infrastructure.mapper.ObjectMapperUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/onibus")
@RequiredArgsConstructor
public class OnibusController implements OnibusControllerInterface {

    private final OnibusServiceInterface onibusService;
    private final ObjectMapperUtil mapper;

    @Override
    @PostMapping
    public ResponseEntity<OnibusResponseDto> cadastrarOnibus(
            @RequestBody @Valid OnibusRequestDto dto) {

        Onibus salvo = onibusService.cadastrarOnibus(mapper.map(dto, Onibus.class));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapper.map(salvo, OnibusResponseDto.class));
    }

    @Override
    @GetMapping
    public ResponseEntity<Page<OnibusResponseDto>> listarOnibus(
            @PageableDefault(size = 10, sort = "placa") Pageable pageable) {

        Page<OnibusResponseDto> pagina = onibusService.listarOnibus(pageable)
                .map(onibus -> mapper.map(onibus, OnibusResponseDto.class));
        return ResponseEntity.ok(pagina);
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarOnibus(@PathVariable Long id) {
        onibusService.deletarOnibus(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    @PutMapping("/{id}")
    public ResponseEntity<OnibusResponseDto> editarOnibus(
            @PathVariable Long id,
            @RequestBody @Valid OnibusRequestDto dto) {

        Onibus atualizado = onibusService.editarOnibus(id, mapper.map(dto, Onibus.class));
        return ResponseEntity.ok(mapper.map(atualizado, OnibusResponseDto.class));
    }
}