package org.example.examen.data.mappers;

import org.example.examen.data.modelo.CasaEntity;
import org.example.examen.domain.modelo.Casa;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = DireccionMapper.class)
public interface CasaMapper {

    @Mapping(source = "usuario.id", target = "usuarioId")
    @Mapping(source = "usuario.name", target = "usuario")
    Casa toModel(CasaEntity entity);

    @Mapping(target = "usuario", ignore = true)
    CasaEntity toEntity(Casa casa);

    List<Casa> toModelList(List<CasaEntity> entities);
}

