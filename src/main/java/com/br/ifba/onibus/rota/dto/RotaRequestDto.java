package com.br.ifba.onibus.rota.dto;

import com.br.ifba.onibus.rota.model.Turno;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RotaRequestDto {

    @JsonProperty("nome")
    @NotBlank(message = "O nome da rota é obrigatório!")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres!")
    private String nome;

    @JsonProperty("turno")
    @NotNull(message = "O turno é obrigatório!")
    private Turno turno;

    @JsonProperty("onibusId")
    @NotNull(message = "O ônibus é obrigatório!")
    private Long onibusId;

    @JsonProperty("motoristaId")
    @NotNull(message = "O motorista é obrigatório!")
    private Long motoristaId;
}