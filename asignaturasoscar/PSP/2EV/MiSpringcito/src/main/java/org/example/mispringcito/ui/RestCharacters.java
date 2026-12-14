package org.example.mispringcito.ui;

import jakarta.servlet.http.HttpSession;
import org.example.mispringcito.data.model.CharacterEntity;
import org.example.mispringcito.data.repositories.CharactersRepository;
import org.example.mispringcito.domain.model.Character;
import org.example.mispringcito.domain.services.CharacterService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/characters")
public class RestCharacters {

    private final CharacterService characterService;

    public RestCharacters(CharacterService characterService) {
        this.characterService = characterService;
    }

    @GetMapping
    public List<CharacterEntity> findAll() {
        return characterService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CharacterEntity> findById(@PathVariable int id, HttpSession session) {
        if(characterService.findById(id).isPresent()) {
            return new ResponseEntity<>(characterService.findById(id).get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/addcharacter")
    @ResponseStatus(HttpStatus.CREATED)
    public CharacterEntity save(@RequestBody CharacterEntity character, HttpSession session) {
        return characterService.save(character);
    }

    @PutMapping("/updatecharacter")
    @ResponseStatus(HttpStatus.OK)
    public CharacterEntity update(@RequestBody CharacterEntity character, @RequestParam int id, HttpSession session) {
        return characterService.update(character).get();
    }

    @DeleteMapping("/deletecharacter")
    public void delete(@RequestParam int id, HttpSession session) {
        characterService.delete(id);
    }



    /*
    public Optional<Character> findById(int id) {
        return charactersRepository.findById(id);
    }

    public Character save(Character character) {
        urn charactersRepository.save(character);
    }

    public Optional<Character> update(int id, Character character) {
        return charactersRepository.update(id, character);
    }

    public boolean delete(int id) {
        return charactersRepository.delete(id);
    }
     */
}
