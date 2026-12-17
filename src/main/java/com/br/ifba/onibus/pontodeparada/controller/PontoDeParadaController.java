package com.br.ifba.onibus.pontodeparada.controller;

import com.br.ifba.onibus.infrastructure.mapper.ObjectMapperUtil;
import com.br.ifba.onibus.pontodeparada.dto.PontoDeParadaDto;
import com.br.ifba.onibus.pontodeparada.dto.PontoDeParadaResponseDto;
import com.br.ifba.onibus.pontodeparada.model.PontoDeParada;
import com.br.ifba.onibus.pontodeparada.service.PontoDeParadaServiceInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pontos-de-parada")
@RequiredArgsConstructor
public class PontoDeParadaController implements PontoDeParadaControllerInterface {

    private final PontoDeParadaServiceInterface pontoDeParadaService;
    private final ObjectMapperUtil mapper;

    @Override
    @PostMapping
    public ResponseEntity<PontoDeParadaResponseDto> cadastrarPontoDeParada(
            @RequestBody @Valid PontoDeParadaDto dto) {

        PontoDeParada salvo = pontoDeParadaService
                .cadastrarPontoDeParada(mapper.map(dto, PontoDeParada.class));

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapper.map(salvo, PontoDeParadaResponseDto.class));
    }

    @Override
    @GetMapping
    public ResponseEntity<Page<PontoDeParadaResponseDto>> listarPontoDeParada(
            @PageableDefault(size = 10, sort = "nome") Pageable pageable) {

        Page<PontoDeParadaResponseDto> pagina = pontoDeParadaService.listarPontoDeParada(pageable)
                .map(ponto -> mapper.map(ponto, PontoDeParadaResponseDto.class));

        return ResponseEntity.ok(pagina);
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarPontoDeParada(@PathVariable Long id) {
        pontoDeParadaService.deletarPontoDeParada(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    @PutMapping("/{id}")
    public ResponseEntity<PontoDeParadaResponseDto> editarPontoDeParada(
            @PathVariable Long id,
            @RequestBody @Valid PontoDeParadaDto dto) {

        PontoDeParada atualizado = pontoDeParadaService
                .editarPontoDeParada(id, mapper.map(dto, PontoDeParada.class));

        return ResponseEntity.ok(mapper.map(atualizado, PontoDeParadaResponseDto.class));
    }
}