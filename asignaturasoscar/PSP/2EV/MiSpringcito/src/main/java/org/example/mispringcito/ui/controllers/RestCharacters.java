package org.example.mispringcito.ui.controllers;

import jakarta.servlet.http.HttpSession;
import org.example.mispringcito.domain.model.TekkenCharacter;
import org.example.mispringcito.domain.services.CharacterService;
import org.example.mispringcito.ui.interceptor.RequiresAuth;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/characters")
public class RestCharacters {

    private final CharacterService characterService;

    public RestCharacters(CharacterService characterService) {
        this.characterService = characterService;
    }

    @GetMapping
    public List<TekkenCharacter> findAll() {
        return characterService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TekkenCharacter> findById(@PathVariable int id, HttpSession session) {
        if(characterService.findById(id).isPresent()) {
            return new ResponseEntity<>(characterService.findById(id).get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @RequiresAuth
    @PostMapping("/addcharacter")
    @ResponseStatus(HttpStatus.CREATED)
    public TekkenCharacter save(@RequestBody TekkenCharacter character, HttpSession session) {
        return characterService.save(character);
    }

    @RequiresAuth
    @PutMapping("/updatecharacter")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<TekkenCharacter> update(@RequestParam int id, @RequestBody TekkenCharacter character, HttpSession session) {
        return characterService.update(id, character)
                .map(updated -> new ResponseEntity<>(
                        updated, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @RequiresAuth
    @DeleteMapping("/deletecharacter")
    public void delete(@RequestParam int id, HttpSession session) {
        characterService.delete(id);
    }

}
