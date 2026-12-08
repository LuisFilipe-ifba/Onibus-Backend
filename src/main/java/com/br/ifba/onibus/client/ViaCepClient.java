package com.br.ifba.onibus.client;

import com.br.ifba.onibus.client.dto.EnderecoResponseDto;
import com.br.ifba.onibus.infrastructure.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.time.Duration;

@Component
@RequiredArgsConstructor
public class ViaCepClient {

    private final WebClient viaCepWebClient;
    /*
    Este método busca informações de endereço com base no CEP fornecido. Ele utiliza o WebClient para
    fazer uma requisição HTTP GET para a API ViaCEP, que retorna os dados do endereço em formato JSON.
    O método valida o CEP antes de fazer a requisição e trata possíveis erros, lançando exceções apropriadas quando necessário. */
    public EnderecoResponseDto buscarPorCep(String cep) {
        if (cep == null || !cep.matches("\\d{8}")) {
            throw new BusinessException("O CEP deve conter exatamente 8 números.");
        }

        try {
            EnderecoResponseDto endereco = viaCepWebClient.get()
                    .uri("/{cep}/json/", cep)
                    .retrieve()
                    .bodyToMono(EnderecoResponseDto.class)
                    .block(Duration.ofSeconds(5));

            if (endereco == null || Boolean.TRUE.equals(endereco.getErro())) {
                throw new BusinessException("CEP não encontrado: " + cep);
            }
            return endereco;

        } catch (WebClientResponseException | WebClientRequestException e) {
            throw new BusinessException("Não foi possível consultar o serviço de CEP.", e);
        }
    }
}