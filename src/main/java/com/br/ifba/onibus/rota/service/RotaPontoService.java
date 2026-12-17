package com.br.ifba.onibus.rota.service;

import com.br.ifba.onibus.infrastructure.exception.BusinessException;
import com.br.ifba.onibus.pontodeparada.model.PontoDeParada;
import com.br.ifba.onibus.pontodeparada.repository.PontoDeParadaRepository;
import com.br.ifba.onibus.rota.model.Rota;
import com.br.ifba.onibus.rota.model.RotaPonto;
import com.br.ifba.onibus.rota.repository.RotaPontoRepository;
import com.br.ifba.onibus.rota.repository.RotaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class RotaPontoService implements RotaPontoServiceInterface {

    private final RotaPontoRepository rotaPontoRepository;
    private final RotaRepository rotaRepository;
    private final PontoDeParadaRepository pontoDeParadaRepository;

    @Override
    @Transactional
    public RotaPonto cadastrarRotaPonto(Long rotaId, Long pontoId, RotaPonto dados) {
        Rota rota = buscarRota(rotaId);
        PontoDeParada ponto = buscarPonto(pontoId);

        if (rotaPontoRepository.existsByRotaIdAndOrdem(rotaId, dados.getOrdem())) {
            throw new BusinessException("Já existe um ponto na posição " + dados.getOrdem()
                    + " desta rota.");
        }
        validarHorario(rotaId, dados.getOrdem(), dados.getHorarioPrevisto(), null);

        dados.setRota(rota);
        dados.setPonto(ponto);
        return rotaPontoRepository.save(dados);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RotaPonto> listarRotaPonto(Long rotaId) {
        if (!rotaRepository.existsById(rotaId)) {
            throw new BusinessException("Rota não encontrada com id: " + rotaId);
        }
        return rotaPontoRepository.findByRotaIdOrderByOrdemAsc(rotaId);
    }

    @Override
    @Transactional
    public void deletarRotaPonto(Long rotaId, Long id) {
        RotaPonto rotaPonto = buscarRotaPonto(rotaId, id);
        rotaPontoRepository.delete(rotaPonto);
    }

    @Override
    @Transactional
    public RotaPonto editarRotaPonto(Long rotaId, Long id, Long pontoId, RotaPonto dados) {
        RotaPonto rotaPonto = buscarRotaPonto(rotaId, id);
        PontoDeParada ponto = buscarPonto(pontoId);

        if (rotaPontoRepository.existsByRotaIdAndOrdemAndIdNot(rotaId, dados.getOrdem(), id)) {
            throw new BusinessException("Já existe outro ponto na posição " + dados.getOrdem()
                    + " desta rota.");
        }
        validarHorario(rotaId, dados.getOrdem(), dados.getHorarioPrevisto(), id);

        rotaPonto.setPonto(ponto);
        rotaPonto.setOrdem(dados.getOrdem());
        rotaPonto.setHorarioPrevisto(dados.getHorarioPrevisto());

        return rotaPontoRepository.save(rotaPonto);
    }

    private Rota buscarRota(Long id) {
        return rotaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Rota não encontrada com id: " + id));
    }

    private PontoDeParada buscarPonto(Long id) {
        return pontoDeParadaRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        "Ponto de parada não encontrado com id: " + id));
    }

    private RotaPonto buscarRotaPonto(Long rotaId, Long id) {
        return rotaPontoRepository.findByIdAndRotaId(id, rotaId)
                .orElseThrow(() -> new BusinessException(
                        "Ponto " + id + " não encontrado na rota " + rotaId));
    }

    // Garante que os horários cresçam junto com a ordem:
    // paradas anteriores devem ter horário menor, posteriores, horário maior.
    private void validarHorario(Long rotaId, int ordem, LocalTime horario, Long idIgnorado) {
        for (RotaPonto outro : rotaPontoRepository.findByRotaIdOrderByOrdemAsc(rotaId)) {
            if (Objects.equals(outro.getId(), idIgnorado)) {
                continue;
            }
            boolean vemAntes = outro.getOrdem() < ordem;
            if (vemAntes && !horario.isAfter(outro.getHorarioPrevisto())) {
                throw new BusinessException("O horário deve ser posterior ao da parada "
                        + outro.getOrdem() + " (" + outro.getHorarioPrevisto() + ").");
            }
            if (!vemAntes && !horario.isBefore(outro.getHorarioPrevisto())) {
                throw new BusinessException("O horário deve ser anterior ao da parada "
                        + outro.getOrdem() + " (" + outro.getHorarioPrevisto() + ").");
            }
        }
    }
}