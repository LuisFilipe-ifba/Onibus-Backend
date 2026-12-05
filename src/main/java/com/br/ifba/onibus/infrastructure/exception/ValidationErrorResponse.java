package com.br.ifba.onibus.infrastructure.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@AllArgsConstructor
public class ValidationErrorResponse {

    private int status;
    private String erro;
    private String mensagem;
    private String caminho;
    private LocalDateTime timestamp;
    private List<CampoErro> campos;

    @Getter
    @AllArgsConstructor
    public static class CampoErro {
        private String campo;
        private String mensagem;
    }
}