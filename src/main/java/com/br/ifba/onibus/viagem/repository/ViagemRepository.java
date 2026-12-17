package com.br.ifba.onibus.viagem.repository;

import com.br.ifba.onibus.viagem.model.StatusViagem;
import com.br.ifba.onibus.viagem.model.TipoViagem;
import com.br.ifba.onibus.viagem.model.Viagem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ViagemRepository extends JpaRepository<Viagem, Long> {

    boolean existsByRotaIdAndDataAndTipo(Long rotaId, LocalDate data, TipoViagem tipo);

    boolean existsByRotaIdAndDataAndTipoAndIdNot(Long rotaId, LocalDate data,
                                                 TipoViagem tipo, Long id);

    List<Viagem> findByDataAndStatus(LocalDate data, StatusViagem status);

    @Override
    @EntityGraph(attributePaths = {"rota"})
    Page<Viagem> findAll(Pageable pageable);

    @EntityGraph(attributePaths = {"rota"})
    Page<Viagem> findByData(LocalDate data, Pageable pageable);
}