package com.example.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.dao.TelefonoDao;
import com.example.entities.Telefono;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TelefonoServiceImpl implements TelefonoService {
    
    private final TelefonoDao telefonoDao;

    @Override
    public List<Telefono> listar() {

        return telefonoDao.findAll();

    }

    @Override
    public Telefono guardar(Telefono telefono) {
       
        return telefonoDao.save(telefono);

    }

    @Override
    public Optional<Telefono> buscarPorId(Long idTelefono) {
        
        return telefonoDao.findById(idTelefono);
        
    }

    @Override
    public void eliminar(Long idTelefono) {
        
        telefonoDao.deleteById(idTelefono);

    }

}
