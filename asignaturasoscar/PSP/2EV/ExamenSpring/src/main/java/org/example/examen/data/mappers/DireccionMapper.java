package org.example.examen.data.mappers;

import org.example.examen.data.modelo.DireccionEntity;
import org.example.examen.domain.modelo.Direccion;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DireccionMapper {

    Direccion toModel(DireccionEntity entity);

    DireccionEntity toEntity(Direccion direccion);

    List<Direccion> toModelList(List<DireccionEntity> entities);
}

