package org.example.mispringcito.data.repositories;

import org.example.mispringcito.data.model.CharacterEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CharacterRepository extends JpaRepository<CharacterEntity, Integer> {

}
