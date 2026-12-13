package com.br.ifba.onibus.pontodeparada.service;

import com.br.ifba.onibus.infrastructure.exception.BusinessException;
import com.br.ifba.onibus.pontodeparada.model.PontoDeParada;
import com.br.ifba.onibus.pontodeparada.repository.PontoDeParadaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PontoDeParadaService implements PontoDeParadaServiceInterface {

    private final PontoDeParadaRepository pontoDeParadaRepository;

    @Override
    @Transactional
    public PontoDeParada cadastrarPontoDeParada(PontoDeParada pontoDeParada) {
        return pontoDeParadaRepository.save(pontoDeParada);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PontoDeParada> listarPontoDeParada(Pageable pageable) {
        return pontoDeParadaRepository.findAll(pageable);
    }

    @Override
    @Transactional
    public void deletarPontoDeParada(Long id) {
        if (!pontoDeParadaRepository.existsById(id)) {
            throw new BusinessException("Ponto de parada não encontrado com id: " + id);
        }
        pontoDeParadaRepository.deleteById(id);
    }

    @Override
    @Transactional
    public PontoDeParada editarPontoDeParada(Long id, PontoDeParada dados) {
        PontoDeParada ponto = pontoDeParadaRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        "Ponto de parada não encontrado com id: " + id));

        ponto.setNome(dados.getNome());
        ponto.setDescricao(dados.getDescricao());
        ponto.setEndereco(dados.getEndereco());
        ponto.setLatitude(dados.getLatitude());
        ponto.setLongitude(dados.getLongitude());

        return pontoDeParadaRepository.save(ponto);
    }
}