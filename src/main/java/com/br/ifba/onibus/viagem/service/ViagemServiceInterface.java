package com.br.ifba.onibus.viagem.service;

import com.br.ifba.onibus.viagem.model.Viagem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;

public interface ViagemServiceInterface {

    Viagem cadastrarViagem(Long rotaId, Viagem dados);

    Page<Viagem> listarViagem(LocalDate data, Pageable pageable);

    void deletarViagem(Long id);

    Viagem editarViagem(Long id, Long rotaId, Viagem dados);

    Viagem iniciarViagem(Long id);

    Viagem concluirViagem(Long id);

    Viagem cancelarViagem(Long id);
}