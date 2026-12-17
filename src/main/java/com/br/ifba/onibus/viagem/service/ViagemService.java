package com.br.ifba.onibus.viagem.service;

import com.br.ifba.onibus.frota.model.Onibus;
import com.br.ifba.onibus.frota.model.StatusOnibus;
import com.br.ifba.onibus.infrastructure.exception.BusinessException;
import com.br.ifba.onibus.rota.model.Rota;
import com.br.ifba.onibus.rota.repository.RotaPontoRepository;
import com.br.ifba.onibus.rota.repository.RotaRepository;
import com.br.ifba.onibus.viagem.model.StatusViagem;
import com.br.ifba.onibus.viagem.model.Viagem;
import com.br.ifba.onibus.viagem.repository.ViagemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class ViagemService implements ViagemServiceInterface {

    private final ViagemRepository viagemRepository;
    private final RotaRepository rotaRepository;
    private final RotaPontoRepository rotaPontoRepository;

    @Override
    @Transactional
    public Viagem cadastrarViagem(Long rotaId, Viagem dados) {
        Rota rota = buscarRota(rotaId);
        validarData(dados.getData());

        if (viagemRepository.existsByRotaIdAndDataAndTipo(rotaId, dados.getData(), dados.getTipo())) {
            throw new BusinessException("Já existe uma viagem de " + dados.getTipo()
                    + " desta rota em " + dados.getData() + ".");
        }

        dados.setRota(rota);
        dados.setStatus(StatusViagem.AGENDADA);
        return viagemRepository.save(dados);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Viagem> listarViagem(LocalDate data, Pageable pageable) {
        if (data != null) {
            return viagemRepository.findByData(data, pageable);
        }
        return viagemRepository.findAll(pageable);
    }

    @Override
    @Transactional
    public void deletarViagem(Long id) {
        Viagem viagem = buscarViagem(id);

        if (viagem.getStatus() == StatusViagem.EM_ANDAMENTO) {
            throw new BusinessException("Não é possível excluir uma viagem em andamento. "
                    + "Conclua ou cancele antes.");
        }
        viagemRepository.delete(viagem);
    }

    @Override
    @Transactional
    public Viagem editarViagem(Long id, Long rotaId, Viagem dados) {
        Viagem viagem = buscarViagem(id);

        if (viagem.getStatus() != StatusViagem.AGENDADA) {
            throw new BusinessException("Só é possível editar viagens com status AGENDADA.");
        }

        Rota rota = buscarRota(rotaId);
        validarData(dados.getData());

        if (viagemRepository.existsByRotaIdAndDataAndTipoAndIdNot(
                rotaId, dados.getData(), dados.getTipo(), id)) {
            throw new BusinessException("Já existe outra viagem de " + dados.getTipo()
                    + " desta rota em " + dados.getData() + ".");
        }

        viagem.setRota(rota);
        viagem.setData(dados.getData());
        viagem.setTipo(dados.getTipo());
        return viagemRepository.save(viagem);
    }

    @Override
    @Transactional
    public Viagem iniciarViagem(Long id) {
        Viagem viagem = buscarViagem(id);

        if (viagem.getStatus() != StatusViagem.AGENDADA) {
            throw new BusinessException("Só é possível iniciar viagens com status AGENDADA.");
        }
        if (!viagem.getData().equals(LocalDate.now())) {
            throw new BusinessException("A viagem só pode ser iniciada na data agendada ("
                    + viagem.getData() + ").");
        }

        Rota rota = viagem.getRota();
        if (!rotaPontoRepository.existsByRotaId(rota.getId())) {
            throw new BusinessException("A rota não possui pontos de parada cadastrados.");
        }

        Onibus onibus = rota.getOnibus();
        if (onibus.getStatus() != StatusOnibus.DISPONIVEL) {
            throw new BusinessException("O ônibus " + onibus.getPlaca()
                    + " não está disponível (status atual: " + onibus.getStatus() + ").");
        }

        onibus.setStatus(StatusOnibus.EM_VIAGEM);
        viagem.setStatus(StatusViagem.EM_ANDAMENTO);
        return viagemRepository.save(viagem);
    }

    @Override
    @Transactional
    public Viagem concluirViagem(Long id) {
        Viagem viagem = buscarViagem(id);

        if (viagem.getStatus() != StatusViagem.EM_ANDAMENTO) {
            throw new BusinessException("Só é possível concluir viagens EM_ANDAMENTO.");
        }

        viagem.getRota().getOnibus().setStatus(StatusOnibus.DISPONIVEL);
        viagem.setStatus(StatusViagem.CONCLUIDA);
        return viagemRepository.save(viagem);
    }

    @Override
    @Transactional
    public Viagem cancelarViagem(Long id) {
        Viagem viagem = buscarViagem(id);

        if (viagem.getStatus() != StatusViagem.AGENDADA
                && viagem.getStatus() != StatusViagem.EM_ANDAMENTO) {
            throw new BusinessException("Só é possível cancelar viagens AGENDADAS ou EM_ANDAMENTO.");
        }

        // Se já tinha saído, o ônibus volta a ficar disponível
        if (viagem.getStatus() == StatusViagem.EM_ANDAMENTO) {
            viagem.getRota().getOnibus().setStatus(StatusOnibus.DISPONIVEL);
        }

        viagem.setStatus(StatusViagem.CANCELADA);
        return viagemRepository.save(viagem);
    }

    private Viagem buscarViagem(Long id) {
        return viagemRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Viagem não encontrada com id: " + id));
    }

    private Rota buscarRota(Long id) {
        return rotaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Rota não encontrada com id: " + id));
    }

    private void validarData(LocalDate data) {
        if (data.isBefore(LocalDate.now())) {
            throw new BusinessException("A data da viagem não pode ser anterior a hoje.");
        }
    }
}