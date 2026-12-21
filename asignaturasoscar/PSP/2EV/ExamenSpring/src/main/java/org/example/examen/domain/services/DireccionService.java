package org.example.examen.domain.services;

import org.example.examen.data.DireccionRepository;
import org.example.examen.data.mappers.DireccionMapper;
import org.example.examen.domain.modelo.Direccion;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DireccionService {

    private final DireccionRepository direccionRepository;

    private final DireccionMapper direccionMapper;


    public DireccionService(DireccionRepository direccionRepository, DireccionMapper direccionMapper) {
        this.direccionRepository = direccionRepository;
        this.direccionMapper = direccionMapper;
    }

    public Optional<Direccion> findById(long id){
        return direccionRepository.findById(id)
                .map(direccionMapper::toModel);
    }
}
