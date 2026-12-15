package com.br.ifba.onibus.frota.service;

import com.br.ifba.onibus.frota.model.Onibus;
import com.br.ifba.onibus.frota.repository.OnibusRepository;
import com.br.ifba.onibus.infrastructure.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OnibusService implements OnibusServiceInterface {

    private final OnibusRepository onibusRepository;

    @Override
    @Transactional
    public Onibus cadastrarOnibus(Onibus onibus) {
        onibus.setPlaca(normalizarPlaca(onibus.getPlaca()));

        if (onibusRepository.existsByPlaca(onibus.getPlaca())) {
            throw new BusinessException("Já existe um ônibus com a placa " + onibus.getPlaca());
        }
        return onibusRepository.save(onibus);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Onibus> listarOnibus(Pageable pageable) {
        return onibusRepository.findAll(pageable);
    }

    @Override
    @Transactional
    public void deletarOnibus(Long id) {
        if (!onibusRepository.existsById(id)) {
            throw new BusinessException("Ônibus não encontrado com id: " + id);
        }
        onibusRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Onibus editarOnibus(Long id, Onibus dados) {
        Onibus onibus = onibusRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Ônibus não encontrado com id: " + id));

        String placa = normalizarPlaca(dados.getPlaca());
        if (onibusRepository.existsByPlacaAndIdNot(placa, id)) {
            throw new BusinessException("Já existe outro ônibus com a placa " + placa);
        }

        onibus.setPlaca(placa);
        onibus.setModelo(dados.getModelo());
        onibus.setCapacidade(dados.getCapacidade());
        onibus.setAno(dados.getAno());
        onibus.setStatus(dados.getStatus());

        return onibusRepository.save(onibus);
    }

    // Padroniza a placa: maiúsculas e sem hífen (ex.: abc-1234 -> ABC1234)
    private String normalizarPlaca(String placa) {
        return placa.toUpperCase().replace("-", "");
    }
}