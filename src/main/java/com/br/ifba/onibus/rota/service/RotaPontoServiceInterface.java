package com.br.ifba.onibus.rota.service;

import com.br.ifba.onibus.rota.model.RotaPonto;

import java.util.List;

public interface RotaPontoServiceInterface {

    RotaPonto cadastrarRotaPonto(Long rotaId, Long pontoId, RotaPonto dados);

    List<RotaPonto> listarRotaPonto(Long rotaId);

    void deletarRotaPonto(Long rotaId, Long id);

    RotaPonto editarRotaPonto(Long rotaId, Long id, Long pontoId, RotaPonto dados);
}