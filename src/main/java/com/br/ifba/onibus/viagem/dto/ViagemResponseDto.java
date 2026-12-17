package com.br.ifba.onibus.viagem.dto;

import com.br.ifba.onibus.viagem.model.StatusViagem;
import com.br.ifba.onibus.viagem.model.TipoViagem;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ViagemResponseDto {

    //private Long id;
    //private Long rotaId;
    private String rotaNome;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate data;

    private TipoViagem tipo;
    private StatusViagem status;
}