package com.br.ifba.onibus.pontodeparada.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PontoDeParadaResponseDto {

    private Long id;
    private String nome;
    private String descricao;
    private String endereco;
    private Double latitude;
    private Double longitude;
}