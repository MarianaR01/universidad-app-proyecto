package com.example.services;

import java.util.List;
import java.util.Optional;

import com.example.entities.Facultad;

public interface FacultadService {

    List<Facultad> listar();
    Facultad guardar(Facultad facultad);
    Optional<Facultad> buscarPorId(Long id);
    void eliminar(Long id);

}
