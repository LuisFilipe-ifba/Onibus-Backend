package com.br.ifba.onibus.infrastructure.mapper.config;

import com.br.ifba.onibus.viagem.dto.ViagemResponseDto;
import com.br.ifba.onibus.viagem.model.Viagem;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ViagemMapperConfig {

    private final ModelMapper modelMapper;

    @PostConstruct
    public void configure() {

        modelMapper.typeMap(Viagem.class, ViagemResponseDto.class)
                .addMappings(mapper -> {

                    mapper.map(
                            src -> src.getRota().getNome(),
                            ViagemResponseDto::setRotaNome
                    );
                });
    }
}