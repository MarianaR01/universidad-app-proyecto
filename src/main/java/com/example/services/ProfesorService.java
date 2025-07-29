package com.example.services;

import java.util.List;
import java.util.Optional;

import com.example.entities.Profesor;

public interface ProfesorService {

    List<Profesor> listar();
    Optional<Profesor> obtenerPorId(Long id);
    Profesor guardar(Profesor profesor);
    void eliminar(Long id);
    
}
