package com.example.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.dao.EstudianteDao;
import com.example.entities.Estudiante;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EstudianteServiceImpl implements EstudianteService {
    
    private final EstudianteDao estudianteDao;

    @Override
    public List<Estudiante> listar() {
        
        return estudianteDao.findAll();

    }

    @Override
    public Estudiante guardar(Estudiante estudiante) {
        
        return estudianteDao.save(estudiante);

    }

    @Override
    public Optional<Estudiante> buscarPorId(Long idEstudiante) {
        
        return estudianteDao.findById(idEstudiante);
    }

    @Override
    public void eliminar(Long idEstudiante) {

        estudianteDao.deleteById(idEstudiante);

    }

}
