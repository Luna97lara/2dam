package org.example.examen.data;

import org.example.examen.data.modelo.CasaEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CasaRepository extends JpaRepository<CasaEntity, Long> {

    List<CasaEntity> findByUsuarioId(Long usuarioId);

    List<CasaEntity> findAll();

    Optional<CasaEntity> findById(Long id);
}

