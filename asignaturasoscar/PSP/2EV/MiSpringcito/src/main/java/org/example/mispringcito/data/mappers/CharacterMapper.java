package org.example.mispringcito.data.mappers;

import org.example.mispringcito.data.model.CharacterEntity;
import org.example.mispringcito.domain.model.TekkenCharacter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.Optional;

@Mapper(componentModel="spring")
public interface CharacterMapper {


    TekkenCharacter toModel(CharacterEntity entity);

    CharacterEntity toEntity(TekkenCharacter character);

    List<TekkenCharacter> toModelList(List<CharacterEntity> entities);
}

