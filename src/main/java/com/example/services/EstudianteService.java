package com.example.services;

import java.util.List;
import java.util.Optional;

import com.example.entities.Estudiante;

public interface EstudianteService {

    List<Estudiante> listar();
    Estudiante guardar(Estudiante e);
    Optional<Estudiante> buscarPorId(Long id);
    void eliminar(Long id);

}
