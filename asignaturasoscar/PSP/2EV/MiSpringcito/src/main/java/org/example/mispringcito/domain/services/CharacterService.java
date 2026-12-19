package org.example.mispringcito.domain.services;

import org.example.mispringcito.data.mappers.CharacterMapper;
import org.example.mispringcito.data.model.CharacterEntity;
import org.example.mispringcito.data.repositories.CharacterRepository;
import org.example.mispringcito.domain.model.TekkenCharacter;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CharacterService {

    private final CharacterRepository charactersRepository;

    private final CharacterMapper characterMapper;


    public CharacterService(CharacterRepository charactersRepository, CharacterMapper characterMapper) {
        this.charactersRepository = charactersRepository;
        this.characterMapper = characterMapper;
    }

    public List<TekkenCharacter> findAll() {
        return characterMapper.toModelList(charactersRepository.findAll());
    }

    public Optional<TekkenCharacter> findById(int id) {
        return charactersRepository.findById(id)
                .map(characterMapper::toModel);
    }

    public TekkenCharacter save(TekkenCharacter character) {
        CharacterEntity entity = characterMapper.toEntity(character);
        CharacterEntity saved = charactersRepository.save(entity);
        return characterMapper.toModel(saved);
    }

    public Optional<TekkenCharacter> update(int id, TekkenCharacter character) {
        return charactersRepository.findById(id)
                .map(existing -> {
                    existing.setName(character.name());
                    existing.setCountry(character.country());

                    CharacterEntity updated = charactersRepository.save(existing);
                    return characterMapper.toModel(updated);
                });
    }

    public void delete(int id) {
        charactersRepository.deleteById(id);
    }


}
