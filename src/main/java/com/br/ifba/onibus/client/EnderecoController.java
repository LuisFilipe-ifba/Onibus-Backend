package com.br.ifba.onibus.client;

import com.br.ifba.onibus.client.dto.EnderecoResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/enderecos")
@RequiredArgsConstructor
public class EnderecoController {

    private final ViaCepClient viaCepClient;

    // Endpoint para buscar informações de endereço com base no CEP fornecido.
    @GetMapping("/{cep}")
    public ResponseEntity<EnderecoResponseDto> buscarPorCep(@PathVariable String cep) {
        return ResponseEntity.ok(viaCepClient.buscarPorCep(cep));
    }
}