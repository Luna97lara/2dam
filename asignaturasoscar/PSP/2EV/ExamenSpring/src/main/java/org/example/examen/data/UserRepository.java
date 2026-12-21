package org.example.examen.data;


import org.example.examen.data.modelo.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {


    Optional<UserEntity> findByName(String name);

    Optional<UserEntity> findByCodigoActivacion(String codigo);

    boolean existsByName(String name);



}
