package com.br.ifba.onibus.rota.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RotaPontoResponseDto {

    //private Long id;
    //private Long rotaId;
    //private Long pontoId;
    private String pontoNome;
    private String pontoEndereco;
    private Double pontoLatitude;
    private Double pontoLongitude;
    private int ordem;

    @JsonFormat(pattern = "HH:mm")
    private LocalTime horarioPrevisto;
}