
package com.br.ifba.onibus.infrastructure.mapper.config;

import com.br.ifba.onibus.rota.dto.RotaPontoResponseDto;
import com.br.ifba.onibus.rota.model.RotaPonto;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RotaPontoMapperConfig {

    private final ModelMapper modelMapper;

    @PostConstruct
    public void configure() {

        modelMapper.typeMap(
                RotaPonto.class,
                RotaPontoResponseDto.class
        ).addMappings(mapper -> {

            //mapper.map(
            //        src -> src.getRota().getId(),
            //        RotaPontoResponseDto::setRotaId
            //);

            //mapper.map(
            //        src -> src.getPonto().getId(),
            //        RotaPontoResponseDto::setPontoId
            //);

            mapper.map(
                    src -> src.getPonto().getNome(),
                    RotaPontoResponseDto::setPontoNome
            );

            mapper.map(
                    src -> src.getPonto().getEndereco(),
                    RotaPontoResponseDto::setPontoEndereco
            );

            mapper.map(
                    src -> src.getPonto().getLatitude(),
                    RotaPontoResponseDto::setPontoLatitude
            );

            mapper.map(
                    src -> src.getPonto().getLongitude(),
                    RotaPontoResponseDto::setPontoLongitude
            );

        });
    }
}
