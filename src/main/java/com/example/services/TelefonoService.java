package com.example.services;

import java.util.List;
import java.util.Optional;

import com.example.entities.Telefono;

public interface TelefonoService {

    List<Telefono> listar();
    Telefono guardar(Telefono telefono);
    Optional<Telefono> buscarPorId(Long id);
    void eliminar(Long id);

}
