
package com.br.ifba.onibus.infrastructure.mapper;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ObjectMapperUtil {

    private final ModelMapper modelMapper;

    public <Input, Output> Output map(
            final Input object,
            final Class<Output> clazz) {

        return modelMapper.map(object, clazz);
    }

    public <Input, Output> List<Output> mapAll(
            final List<Input> objectList,
            final Class<Output> clazz) {

        return objectList.stream()
                .map(object -> map(object, clazz))
                .toList();
    }
}
