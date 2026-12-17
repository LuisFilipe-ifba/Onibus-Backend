package com.br.ifba.onibus.rota.service;

import com.br.ifba.onibus.frota.model.Onibus;
import com.br.ifba.onibus.frota.repository.OnibusRepository;
import com.br.ifba.onibus.infrastructure.exception.BusinessException;
import com.br.ifba.onibus.rota.model.Rota;
import com.br.ifba.onibus.rota.repository.RotaRepository;
import com.br.ifba.onibus.usuario.model.TipoUsuario;
import com.br.ifba.onibus.usuario.model.Usuario;
import com.br.ifba.onibus.usuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RotaService implements RotaServiceInterface {

    private final RotaRepository rotaRepository;
    private final OnibusRepository onibusRepository;
    private final UsuarioRepository usuarioRepository;

    @Override
    @Transactional
    public Rota cadastrarRota(Rota rota, Long onibusId, Long motoristaId) {
        rota.setOnibus(buscarOnibus(onibusId));
        rota.setMotorista(buscarMotorista(motoristaId));
        return rotaRepository.save(rota);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Rota> listarRota(Pageable pageable) {
        return rotaRepository.findAll(pageable);
    }

    @Override
    @Transactional
    public void deletarRota(Long id) {
        if (!rotaRepository.existsById(id)) {
            throw new BusinessException("Rota não encontrada com id: " + id);
        }
        rotaRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Rota editarRota(Long id, Rota dados, Long onibusId, Long motoristaId) {
        Rota rota = rotaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Rota não encontrada com id: " + id));

        rota.setNome(dados.getNome());
        rota.setTurno(dados.getTurno());
        rota.setOnibus(buscarOnibus(onibusId));
        rota.setMotorista(buscarMotorista(motoristaId));

        return rotaRepository.save(rota);
    }

    private Onibus buscarOnibus(Long id) {
        return onibusRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Ônibus não encontrado com id: " + id));
    }

    private Usuario buscarMotorista(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Usuário não encontrado com id: " + id));

        if (usuario.getTipoUsuario() != TipoUsuario.MOTORISTA) {
            throw new BusinessException("O usuário informado não é um motorista.");
        }
        return usuario;
    }
}