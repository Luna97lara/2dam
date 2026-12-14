package org.example.mispringcito.domain.services;

import org.example.mispringcito.data.model.CharacterEntity;
import org.example.mispringcito.data.repositories.CharacterRepository;
import org.example.mispringcito.data.repositories.CharactersRepository;
import org.example.mispringcito.domain.model.Character;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CharacterService {

    private final CharacterRepository charactersRepository;

    public CharacterService(CharacterRepository charactersRepository) {
        this.charactersRepository = charactersRepository;
    }

    public List<CharacterEntity> findAll() {
        return charactersRepository.findAll();
    }

    public Optional<CharacterEntity> findById(int id) {
        return charactersRepository.findById(id);
    }

    public CharacterEntity save(CharacterEntity character) {
        return charactersRepository.save(character);
    }

    public Optional<CharacterEntity> update(CharacterEntity character) {
        return Optional.of(charactersRepository.save(character));
    }

    public void delete(int id) {
        charactersRepository.deleteById(id);
    }


}
