package com.example.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.dao.FacultadDao;
import com.example.entities.Facultad;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FacultadServiceImpl implements FacultadService {

    private final FacultadDao facultadDao;

    @Override
    public List<Facultad> listar() {
        
        return facultadDao.findAll();

    }

    @Override
    public Facultad guardar(Facultad facultad) {

        return facultadDao.save(facultad);

    }

    @Override
    public Optional<Facultad> buscarPorId(Long idFacultad) {
        
        return facultadDao.findById(idFacultad);
    }

    @Override
    public void eliminar(Long idFacultad) {
        
        facultadDao.deleteById(idFacultad);
        
    }

}
