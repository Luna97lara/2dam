package org.example.mispringcito.data.repositories;

import org.example.mispringcito.data.model.CharacterEntity;
import org.example.mispringcito.data.model.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByUsername(String username);

    boolean existsByName(String name);

    Optional<UserEntity> findByActivateCode(String code);



}
