package com.br.ifba.onibus.frota.dto;

import com.br.ifba.onibus.frota.model.StatusOnibus;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OnibusRequestDto {

    @JsonProperty("placa")
    @NotBlank(message = "A placa é obrigatória!")
    @Pattern(regexp = "(?i)^[A-Z]{3}-?[0-9][A-Z0-9][0-9]{2}$",
            message = "Placa inválida! Use o formato ABC1234 ou ABC1D23.")
    private String placa;

    @JsonProperty("modelo")
    @NotBlank(message = "O modelo é obrigatório!")
    @Size(max = 100, message = "O modelo deve ter no máximo 100 caracteres!")
    private String modelo;

    @JsonProperty("capacidade")
    @Min(value = 1, message = "A capacidade deve ser de pelo menos 1 lugar!")
    @Max(value = 200, message = "A capacidade máxima é 200 lugares!")
    private int capacidade;

    @JsonProperty("ano")
    @Min(value = 1980, message = "O ano deve ser 1980 ou posterior!")
    @Max(value = 2100, message = "Ano inválido!")
    private int ano;

    @JsonProperty("status")
    @NotNull(message = "O status é obrigatório!")
    private StatusOnibus status;
}