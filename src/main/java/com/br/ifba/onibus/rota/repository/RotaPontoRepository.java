package com.br.ifba.onibus.rota.repository;

import com.br.ifba.onibus.rota.model.RotaPonto;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RotaPontoRepository extends JpaRepository<RotaPonto, Long> {

    @EntityGraph(attributePaths = {"ponto"})
    List<RotaPonto> findByRotaIdOrderByOrdemAsc(Long rotaId);

    Optional<RotaPonto> findByIdAndRotaId(Long id, Long rotaId);

    boolean existsByRotaIdAndOrdem(Long rotaId, int ordem);

    boolean existsByRotaIdAndOrdemAndIdNot(Long rotaId, int ordem, Long id);

    boolean existsByRotaId(Long rotaId);
}