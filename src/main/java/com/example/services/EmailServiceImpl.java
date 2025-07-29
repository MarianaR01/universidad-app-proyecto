package com.example.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.dao.EmailDao;
import com.example.entities.Email;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final EmailDao emailDao;

    @Override
    public List<Email> listar() {
        
        return emailDao.findAll();

    }

    @Override
    public Email guardar(Email correo) {
        
        return emailDao.save(correo);

    }

    @Override
    public Optional<Email> buscarPorId(Long idEmail) {
        
        return emailDao.findById(idEmail);

    }

    @Override
    public void eliminar(Long idEmail) {
        
        emailDao.deleteById(idEmail);
    }

}
