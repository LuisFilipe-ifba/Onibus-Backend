package com.br.ifba.onibus.frota.service;

import com.br.ifba.onibus.frota.model.Onibus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OnibusServiceInterface {

    Onibus cadastrarOnibus(Onibus onibus);

    Page<Onibus> listarOnibus(Pageable pageable);

    void deletarOnibus(Long id);

    Onibus editarOnibus(Long id, Onibus dados);
}