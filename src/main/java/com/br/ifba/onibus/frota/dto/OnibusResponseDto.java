package com.br.ifba.onibus.frota.dto;

import com.br.ifba.onibus.frota.model.StatusOnibus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OnibusResponseDto {

    //private Long id;
    private String placa;
    private String modelo;
    private int capacidade;
    private int ano;
    private StatusOnibus status;
}