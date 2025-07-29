package com.example.services;

import java.util.List;
import java.util.Optional;

import com.example.entities.Email;

public interface EmailService {

    List<Email> listar();
    Email guardar(Email correo);
    Optional<Email> buscarPorId(Long id);
    void eliminar(Long id);

}
