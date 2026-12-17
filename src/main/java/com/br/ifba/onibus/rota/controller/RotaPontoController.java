package com.br.ifba.onibus.rota.controller;

import com.br.ifba.onibus.infrastructure.mapper.ObjectMapperUtil;
import com.br.ifba.onibus.rota.dto.RotaPontoRequestDto;
import com.br.ifba.onibus.rota.dto.RotaPontoResponseDto;
import com.br.ifba.onibus.rota.model.RotaPonto;
import com.br.ifba.onibus.rota.service.RotaPontoServiceInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rotas/{rotaId}/pontos")
@RequiredArgsConstructor
public class RotaPontoController implements RotaPontoControllerInterface {

    private final RotaPontoServiceInterface rotaPontoService;
    private final ObjectMapperUtil mapper;

    @Override
    @PostMapping
    public ResponseEntity<RotaPontoResponseDto> cadastrarRotaPonto(
            @PathVariable Long rotaId,
            @RequestBody @Valid RotaPontoRequestDto dto) {

        RotaPonto salvo = rotaPontoService.cadastrarRotaPonto(
                rotaId, dto.getPontoId(), paraEntidade(dto));

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapper.map(salvo, RotaPontoResponseDto.class));
    }

    @Override
    @GetMapping
    public ResponseEntity<List<RotaPontoResponseDto>> listarRotaPonto(@PathVariable Long rotaId) {
        List<RotaPonto> pontos = rotaPontoService.listarRotaPonto(rotaId);
        return ResponseEntity.ok(mapper.mapAll(pontos, RotaPontoResponseDto.class));
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarRotaPonto(
            @PathVariable Long rotaId,
            @PathVariable Long id) {

        rotaPontoService.deletarRotaPonto(rotaId, id);
        return ResponseEntity.noContent().build();
    }

    @Override
    @PutMapping("/{id}")
    public ResponseEntity<RotaPontoResponseDto> editarRotaPonto(
            @PathVariable Long rotaId,
            @PathVariable Long id,
            @RequestBody @Valid RotaPontoRequestDto dto) {

        RotaPonto atualizado = rotaPontoService.editarRotaPonto(
                rotaId, id, dto.getPontoId(), paraEntidade(dto));

        return ResponseEntity.ok(mapper.map(atualizado, RotaPontoResponseDto.class));
    }

    // Conversão manual, pelo mesmo motivo da Rota: as relações são resolvidas no service.
    private RotaPonto paraEntidade(RotaPontoRequestDto dto) {
        RotaPonto rotaPonto = new RotaPonto();
        rotaPonto.setOrdem(dto.getOrdem());
        rotaPonto.setHorarioPrevisto(dto.getHorarioPrevisto());
        return rotaPonto;
    }
}