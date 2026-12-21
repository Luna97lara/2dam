package org.example.examen.domain.services;

import org.example.examen.data.CasaRepository;
import org.example.examen.data.mappers.CasaMapper;
import org.example.examen.data.modelo.CasaEntity;
import org.example.examen.domain.modelo.Casa;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CasaService {

    private final CasaRepository casaRepository;
    private final CasaMapper casaMapper;


    public CasaService(CasaRepository casaRepository, CasaMapper casaMapper) {
        this.casaRepository = casaRepository;
        this.casaMapper = casaMapper;
    }

    public List<Casa> findAll(){
        return casaMapper.toModelList(casaRepository.findAll());
    }

    public Optional<Casa> findById(Long id){
        return casaRepository.findById(id)
                .map(casaMapper::toModel);
    }

    public Casa save(Casa casa){
        CasaEntity entity = casaMapper.toEntity(casa);
        CasaEntity savedEntity = casaRepository.save(entity);
        return casaMapper.toModel(savedEntity);
    }

    public Optional<Casa> update(long id, Casa casa){
        return casaRepository.findById(id)
                .map(existing -> {
                    existing.setNombre(casa.nombre());
                    existing.setDescripcion(casa.descripcion());
                    existing.setDescripcion(casa.descripcion());
                CasaEntity updated = casaRepository.save(existing);
                return casaMapper.toModel(updated);
                });
    }

    public void delete(long id){
        casaRepository.deleteById(id);
    }

}
