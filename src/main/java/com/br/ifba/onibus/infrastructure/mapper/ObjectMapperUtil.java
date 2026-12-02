package com.br.ifba.onibus.infrastructure.mapper;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ObjectMapperUtil {

    private final ModelMapper modelMapper;

    // Converte um objeto para outra classe (ex.: Usuario -> UsuarioResponseDto)
    public <S, D> D map(S origem, Class<D> destinoClass) {
        return modelMapper.map(origem, destinoClass);
    }

    // Copia os valores de um objeto para outro já existente (útil em atualizações)
    public <S, D> void map(S origem, D destino) {
        modelMapper.map(origem, destino);
    }

    // Converte uma lista inteira (ex.: List<Usuario> -> List<UsuarioResponseDto>)
    public <S, D> List<D> mapAll(List<S> origemList, Class<D> destinoClass) {
        return origemList.stream()
                .map(item -> modelMapper.map(item, destinoClass))
                .collect(Collectors.toList());
    }
}