package com.br.ifba.onibus.rota.repository;

import com.br.ifba.onibus.rota.model.Rota;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RotaRepository extends JpaRepository<Rota, Long> {

    @Override
    @EntityGraph(attributePaths = {"onibus", "motorista"})
    Page<Rota> findAll(Pageable pageable);

    boolean existsById(Long id);


}