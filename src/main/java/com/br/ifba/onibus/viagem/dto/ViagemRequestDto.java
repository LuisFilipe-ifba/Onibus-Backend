package com.br.ifba.onibus.viagem.dto;

import com.br.ifba.onibus.viagem.model.TipoViagem;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ViagemRequestDto {

    @JsonProperty("rotaId")
    @NotNull(message = "A rota é obrigatória!")
    private Long rotaId;

    @JsonProperty("data")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "A data é obrigatória!")
    private LocalDate data;

    @JsonProperty("tipo")
    @NotNull(message = "O tipo da viagem é obrigatório (IDA ou VOLTA)!")
    private TipoViagem tipo;
}