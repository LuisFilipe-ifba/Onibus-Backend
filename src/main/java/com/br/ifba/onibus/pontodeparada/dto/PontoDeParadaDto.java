package com.br.ifba.onibus.pontodeparada.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PontoDeParadaDto {

    @JsonProperty("nome")
    @NotBlank(message = "O nome do ponto é obrigatório!")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres!")
    private String nome;

    @JsonProperty("descricao")
    @Size(max = 500, message = "A descrição deve ter no máximo 500 caracteres!")
    private String descricao;

    @JsonProperty("endereco")
    @NotBlank(message = "O endereço é obrigatório!")
    private String endereco;

    @JsonProperty("latitude")
    @NotNull(message = "A latitude é obrigatória!")
    @DecimalMin(value = "-90.0", message = "A latitude deve estar entre -90 e 90!")
    @DecimalMax(value = "90.0", message = "A latitude deve estar entre -90 e 90!")
    private Double latitude;

    @JsonProperty("longitude")
    @NotNull(message = "A longitude é obrigatória!")
    @DecimalMin(value = "-180.0", message = "A longitude deve estar entre -180 e 180!")
    @DecimalMax(value = "180.0", message = "A longitude deve estar entre -180 e 180!")
    private Double longitude;
}