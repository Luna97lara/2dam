//package org.example.mispringcito.data.repositories;
//
//import org.example.mispringcito.domain.model.Character;
//import org.springframework.stereotype.Repository;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//
//@Repository
//public class CharactersRepository {
//    private final List<Character> characters;
//    private int nextId = 4;
//
//
//    public CharactersRepository() {
//        this.characters = new ArrayList<>();
//        characters.add(new Character(1, "Jin", "Japan"));
//        characters.add(new Character(2, "Nina", "Ireland"));
//        characters.add(new Character(3, "Hwoarang", "Korea"));
//        characters.add(new Character(4, "Xiaoyu", "China"));
//        characters.add(new Character(5, "Christie", "Brazil"));
//        characters.add(new Character(6, "Leroy", "USA"));
//    }
//
//
//    public List<Character> findAll() {
//        return new ArrayList<>(characters);
//    }
//
//
//    public Optional<Character> findById(int id) {
//        return characters.stream().filter
//                        (c -> c.id() == id)
//                .findFirst();
//    }
//
//
//    public Character save(Character character) {
//        Character savedCharacter = new Character(nextId++, character.name(), character.country());
//        characters.add(savedCharacter);
//        return savedCharacter;
//    }
//
//
//    public Optional<Character> update(int id, Character character) {
//        return characters.stream()
//                .filter(c -> c.id() == id)
//                .findFirst().map(c ->
//                {
//                    Character updated =
//                            new Character(id,
//                                    character.name(),
//                                    character.country()
//                            );
//                    characters.set(characters.indexOf(c), updated);
//                    return updated;
//                });
//    }
//
//
//    public boolean delete(int id) {
//        return characters.removeIf(c -> c.id() == id);
//    }
//
//
//}
