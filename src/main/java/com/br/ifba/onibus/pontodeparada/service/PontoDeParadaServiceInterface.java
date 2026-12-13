package com.br.ifba.onibus.pontodeparada.service;

import com.br.ifba.onibus.pontodeparada.model.PontoDeParada;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PontoDeParadaServiceInterface {

    PontoDeParada cadastrarPontoDeParada(PontoDeParada pontoDeParada);

    Page<PontoDeParada> listarPontoDeParada(Pageable pageable);

    void deletarPontoDeParada(Long id);

    PontoDeParada editarPontoDeParada(Long id, PontoDeParada dados);
}