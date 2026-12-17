package com.br.ifba.onibus.auth.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequestDto {

    @NotBlank(message = "O e-mail é obrigatório!")
    private String email;

    @NotBlank(message = "A senha é obrigatória!")
    private String senha;
}