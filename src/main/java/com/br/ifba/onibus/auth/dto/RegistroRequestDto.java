package com.br.ifba.onibus.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Cadastro público: sem tipoUsuario, quem se cadastra sozinho é sempre ALUNO
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegistroRequestDto {

    @NotBlank(message = "O nome é obrigatório!")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres!")
    private String nome;

    @NotBlank(message = "O e-mail é obrigatório!")
    @Email(message = "E-mail inválido!")
    private String email;

    @NotBlank(message = "A senha é obrigatória!")
    @Size(min = 6, max = 50, message = "A senha deve ter entre 6 e 50 caracteres!")
    private String senha;

    @NotBlank(message = "O CPF é obrigatório!")
    @Pattern(regexp = "\\d{11}", message = "O CPF deve conter exatamente 11 números!")
    private String cpf;

    @NotBlank(message = "O telefone é obrigatório!")
    @Pattern(regexp = "\\d{10,11}", message = "O telefone deve conter entre 10 e 11 números!")
    private String telefone;
}