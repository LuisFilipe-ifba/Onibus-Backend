package com.br.ifba.onibus.rota.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RotaPontoRequestDto {

    @JsonProperty("pontoId")
    @NotNull(message = "O ponto de parada é obrigatório!")
    private Long pontoId;

    @JsonProperty("ordem")
    @NotNull(message = "A ordem é obrigatória!")
    @Min(value = 1, message = "A ordem deve ser 1 ou maior!")
    private Integer ordem;

    @JsonProperty("horarioPrevisto")
    @JsonFormat(pattern = "HH:mm")
    @NotNull(message = "O horário previsto é obrigatório!")
    private LocalTime horarioPrevisto;
}