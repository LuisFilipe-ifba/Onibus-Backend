package com.br.ifba.onibus.rota.controller;

import com.br.ifba.onibus.infrastructure.mapper.ObjectMapperUtil;
import com.br.ifba.onibus.rota.dto.RotaRequestDto;
import com.br.ifba.onibus.rota.dto.RotaResponseDto;
import com.br.ifba.onibus.rota.model.Rota;
import com.br.ifba.onibus.rota.service.RotaServiceInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rotas")
@RequiredArgsConstructor
public class RotaController implements RotaControllerInterface {

    private final RotaServiceInterface rotaService;
    private final ObjectMapperUtil mapper;

    @Override
    @PostMapping
    public ResponseEntity<RotaResponseDto> cadastrarRota(@RequestBody @Valid RotaRequestDto dto) {
        Rota salva = rotaService.cadastrarRota(
                paraEntidade(dto), dto.getOnibusId(), dto.getMotoristaId());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapper.map(salva, RotaResponseDto.class));
    }

    @Override
    @GetMapping
    public ResponseEntity<Page<RotaResponseDto>> listarRota(
            @PageableDefault(size = 10, sort = "nome") Pageable pageable) {

        Page<RotaResponseDto> pagina = rotaService.listarRota(pageable)
                .map(rota -> mapper.map(rota, RotaResponseDto.class));

        return ResponseEntity.ok(pagina);
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarRota(@PathVariable Long id) {
        rotaService.deletarRota(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    @PutMapping("/{id}")
    public ResponseEntity<RotaResponseDto> editarRota(
            @PathVariable Long id,
            @RequestBody @Valid RotaRequestDto dto) {

        Rota atualizada = rotaService.editarRota(
                id, paraEntidade(dto), dto.getOnibusId(), dto.getMotoristaId());

        return ResponseEntity.ok(mapper.map(atualizada, RotaResponseDto.class));
    }

    // Conversão manual: o ModelMapper criaria objetos Onibus/Usuario "vazios"
    // a partir de onibusId/motoristaId. Quem resolve as relações é o service.
    private Rota paraEntidade(RotaRequestDto dto) {
        Rota rota = new Rota();
        rota.setNome(dto.getNome());
        rota.setTurno(dto.getTurno());
        return rota;
    }
}