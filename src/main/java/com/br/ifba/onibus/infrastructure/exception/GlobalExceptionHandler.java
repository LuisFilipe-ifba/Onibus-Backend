package com.br.ifba.onibus.infrastructure.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Erros de regra de negócio -> 400
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusinessException(
            BusinessException ex, HttpServletRequest request) {

        return montarResposta(HttpStatus.BAD_REQUEST, ex.getMessage(), request);// monta a resposta de erro com status 400 e a mensagem da exceção
    }

    // Qualquer erro inesperado -> 500
    @ExceptionHandler(Exception.class) // captura qualquer exceção que não seja tratada por outros métodos de tratamento de exceção
    public ResponseEntity<ErrorResponse> handleException(
            Exception ex, HttpServletRequest request) {

        return montarResposta(HttpStatus.INTERNAL_SERVER_ERROR,
                "Erro interno no servidor.", request);
    }

    private ResponseEntity<ErrorResponse> montarResposta(
            HttpStatus status, String mensagem, HttpServletRequest request) {

        ErrorResponse body = new ErrorResponse(
                status.value(),
                status.getReasonPhrase(),
                mensagem,
                request.getRequestURI(),
                LocalDateTime.now());

        return ResponseEntity.status(status).body(body);
    }

    //usa o novo método handleValidation para capturar erros de validação de campos e retornar uma resposta personalizada com os detalhes dos campos que falharam na validação.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorResponse> handleValidation(
            MethodArgumentNotValidException ex, HttpServletRequest request) {

        List<ValidationErrorResponse.CampoErro> campos = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(erro -> new ValidationErrorResponse.CampoErro(
                        erro.getField(), erro.getDefaultMessage()))
                .toList();

        ValidationErrorResponse body = new ValidationErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                "Verifique o(s) campo(s) com erro.",
                request.getRequestURI(),
                LocalDateTime.now(),
                campos);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDataIntegrity(
            DataIntegrityViolationException ex, HttpServletRequest request) {

        return montarResposta(HttpStatus.CONFLICT,
                "Operação não permitida: o registro está em uso ou viola uma restrição de dados.",
                request);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleBadCredentials( // captura exceções de credenciais inválidas, como falha na autenticação do usuário
            BadCredentialsException ex, HttpServletRequest request) {

        return montarResposta(HttpStatus.UNAUTHORIZED, ex.getMessage(), request);
    }
}