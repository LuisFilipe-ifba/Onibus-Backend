package com.br.ifba.onibus.usuario.dto;

import com.br.ifba.onibus.usuario.model.TipoUsuario;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioRequestDto {

    @JsonProperty("nome")
    @NotNull(message = "O nome é obrigatório!")
    @NotBlank(message = "O nome não pode ser vazio!")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres!")
    private String nome;

    @JsonProperty("email")
    @NotNull(message = "O e-mail é obrigatório!")
    @NotBlank(message = "O e-mail não pode ser vazio!")
    @Email(message = "E-mail inválido!")
    private String email;

    @JsonProperty("senha")
    @NotNull(message = "A senha é obrigatória!")
    @NotBlank(message = "A senha não pode ser vazia!")
    @Size(min = 6, max = 50, message = "A senha deve ter entre 6 e 50 caracteres!")
    private String senha;

    @JsonProperty("cpf")
    @NotNull(message = "O CPF é obrigatório!")
    @NotBlank(message = "O CPF não pode ser vazio!")
    @Pattern(regexp = "\\d{11}", message = "O CPF deve conter exatamente 11 números!")
    private String cpf;

    @JsonProperty("telefone")
    @Pattern(regexp = "\\d{10,11}", message = "O telefone deve conter entre 10 e 11 números!")
    private String telefone;

    @JsonProperty("tipoUsuario")
    @NotNull(message = "O tipo de usuário é obrigatório!")
    private TipoUsuario tipoUsuario;
}