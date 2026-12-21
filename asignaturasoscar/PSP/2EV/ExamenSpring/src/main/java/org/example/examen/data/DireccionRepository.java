package org.example.examen.data;

import org.example.examen.data.modelo.DireccionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DireccionRepository extends JpaRepository<DireccionEntity, Long> {

    boolean existsByCalleIgnoreCaseAndNumeroIgnoreCaseAndCiudadIgnoreCaseAndProvinciaIgnoreCaseAndCodigoPostalIgnoreCaseAndPaisIgnoreCase(
            String calle,
            String numero,
            String ciudad,
            String provincia,
            String codigoPostal,
            String pais
    );


}
