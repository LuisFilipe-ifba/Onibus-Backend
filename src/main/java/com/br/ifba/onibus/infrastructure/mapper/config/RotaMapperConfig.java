
package com.br.ifba.onibus.infrastructure.mapper.config;

import com.br.ifba.onibus.rota.dto.RotaResponseDto;
import com.br.ifba.onibus.rota.model.Rota;
import com.br.ifba.onibus.frota.dto.OnibusRequestDto;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RotaMapperConfig {

    private final ModelMapper modelMapper;

    @PostConstruct
    public void configure() {

        modelMapper.typeMap(Rota.class, RotaResponseDto.class)
                .addMappings(mapper -> {

                    //mapper.map(
                    //        src -> src.getOnibus().getId(),
                    //        RotaResponseDto::setOnibusId
                    //);

                    mapper.map(
                            src -> src.getOnibus().getPlaca(),
                            RotaResponseDto::setOnibusPlaca
                    );

                    //mapper.map(
                    //        src -> src.getMotorista().getId(),
                    //        RotaResponseDto::setMotoristaId
                    //);

                    mapper.map(
                            src -> src.getMotorista().getNome(),
                            RotaResponseDto::setMotoristaNome
                    );

                });
    }
}
