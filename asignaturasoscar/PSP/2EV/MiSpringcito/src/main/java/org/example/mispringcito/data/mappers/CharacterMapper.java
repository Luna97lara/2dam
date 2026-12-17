package org.example.mispringcito.data.mappers;

import org.example.mispringcito.data.model.CharacterEntity;
import org.example.mispringcito.domain.model.Character;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.Optional;

@Mapper(componentModel="spring")
public interface CharacterMapper {


    Character toModel(CharacterEntity entity);

    CharacterEntity toEntity(Character character);

    List<Character> toModelList(List<CharacterEntity> entities);
}

