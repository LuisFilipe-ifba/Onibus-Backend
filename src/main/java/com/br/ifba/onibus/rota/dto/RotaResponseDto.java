package com.br.ifba.onibus.rota.dto;

import com.br.ifba.onibus.rota.model.Turno;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RotaResponseDto {
    //private Long id;
    //private Long motoristaId;
    //private Long onibusId;
    private String nome;
    private Turno turno;
    private String onibusPlaca;
    private String motoristaNome;
}