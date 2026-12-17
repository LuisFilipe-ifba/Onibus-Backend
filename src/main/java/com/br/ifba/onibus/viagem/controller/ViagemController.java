package com.br.ifba.onibus.viagem.controller;

import com.br.ifba.onibus.infrastructure.mapper.ObjectMapperUtil;
import com.br.ifba.onibus.viagem.dto.ViagemRequestDto;
import com.br.ifba.onibus.viagem.dto.ViagemResponseDto;
import com.br.ifba.onibus.viagem.model.Viagem;
import com.br.ifba.onibus.viagem.service.ViagemServiceInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/viagens")
@RequiredArgsConstructor
public class ViagemController implements ViagemControllerInterface {

    private final ViagemServiceInterface viagemService;
    private final ObjectMapperUtil mapper;

    @Override
    @PostMapping
    public ResponseEntity<ViagemResponseDto> cadastrarViagem(
            @RequestBody @Valid ViagemRequestDto dto) {

        Viagem salva = viagemService.cadastrarViagem(dto.getRotaId(), paraEntidade(dto));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapper.map(salva, ViagemResponseDto.class));
    }

    @Override
    @GetMapping
    public ResponseEntity<Page<ViagemResponseDto>> listarViagem(
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data,
            @PageableDefault(size = 10, sort = "data", direction = Sort.Direction.DESC)
            Pageable pageable) {

        Page<ViagemResponseDto> pagina = viagemService.listarViagem(data, pageable)
                .map(viagem -> mapper.map(viagem, ViagemResponseDto.class));
        return ResponseEntity.ok(pagina);
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarViagem(@PathVariable Long id) {
        viagemService.deletarViagem(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    @PutMapping("/{id}")
    public ResponseEntity<ViagemResponseDto> editarViagem(
            @PathVariable Long id,
            @RequestBody @Valid ViagemRequestDto dto) {

        Viagem atualizada = viagemService.editarViagem(id, dto.getRotaId(), paraEntidade(dto));
        return ResponseEntity.ok(mapper.map(atualizada, ViagemResponseDto.class));
    }

    @Override
    @PatchMapping("/{id}/iniciar")
    public ResponseEntity<ViagemResponseDto> iniciarViagem(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.map(viagemService.iniciarViagem(id), ViagemResponseDto.class));
    }

    @Override
    @PatchMapping("/{id}/concluir")
    public ResponseEntity<ViagemResponseDto> concluirViagem(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.map(viagemService.concluirViagem(id), ViagemResponseDto.class));
    }

    @Override
    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<ViagemResponseDto> cancelarViagem(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.map(viagemService.cancelarViagem(id), ViagemResponseDto.class));
    }

    // Conversão manual da entrada: o service é quem resolve a Rota pelo id.
    private Viagem paraEntidade(ViagemRequestDto dto) {
        Viagem viagem = new Viagem();
        viagem.setData(dto.getData());
        viagem.setTipo(dto.getTipo());
        return viagem;
    }
}