package com.br.ifba.onibus.rota.service;

import com.br.ifba.onibus.rota.model.Rota;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RotaServiceInterface {

    Rota cadastrarRota(Rota rota, Long onibusId, Long motoristaId);

    Page<Rota> listarRota(Pageable pageable);

    void deletarRota(Long id);

    Rota editarRota(Long id, Rota dados, Long onibusId, Long motoristaId);
}