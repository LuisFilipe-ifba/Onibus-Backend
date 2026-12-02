package com.br.ifba.onibus.infrastructure.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

// constrói a resposta de erro que será enviada para o cliente
@Getter
@AllArgsConstructor
public class ErrorResponse {

    private int status;
    private String erro;
    private String mensagem;
    private String caminho;
    private LocalDateTime timestamp;
}