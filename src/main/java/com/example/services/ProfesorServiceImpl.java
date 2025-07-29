package com.example.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.dao.ProfesorDao;
import com.example.entities.Profesor;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProfesorServiceImpl implements ProfesorService {

    private final ProfesorDao profesorDao;

    @Override
    public List<Profesor> listar() {
        
        return profesorDao.findAll();

    }

    @Override
    public Optional<Profesor> obtenerPorId(Long idProfesor) {

        return profesorDao.findById(idProfesor);

    }

    @Override
    public Profesor guardar(Profesor profesor) {
        
        return profesorDao.save(profesor);
    }

    @Override
    public void eliminar(Long idProfesor) {
        
        profesorDao.deleteById(idProfesor);

    }

}
