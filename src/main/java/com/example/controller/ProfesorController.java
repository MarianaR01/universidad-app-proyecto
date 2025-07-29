package com.example.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;
import java.util.logging.Logger;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.entities.Facultad;
import com.example.entities.Profesor;
import com.example.model.Genero;
import com.example.services.FacultadService;
import com.example.services.ProfesorService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/profesores")
@RequiredArgsConstructor
public class ProfesorController {

    private static final Logger LOG = Logger.getLogger("ProfesorController");

    private final ProfesorService profesorService;
    private final FacultadService facultadService;

    @GetMapping
    public String listarProfesores(Model model) {
        model.addAttribute("profesores", profesorService.listar());
        LOG.info("Listando profesores");
        return "profesores/listadoProfesores";
    }

    @GetMapping("/nuevo")
    public String nuevoProfesor(Model model) {
        model.addAttribute("profesor", new Profesor());
        model.addAttribute("facultades", facultadService.listar());
        LOG.info("Formulario de nuevo profesor cargado");
        return "profesores/altaModificacionProfesores";
    }

    @PostMapping("/guardar")
    public String guardarProfesor(@ModelAttribute Profesor profesor,
                                @RequestParam("file") MultipartFile file) {

        if (!file.isEmpty()) {
            try {
                String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
                Path path = Paths.get("src/main/resources/static/uploads/" + fileName);
                Files.copy(file.getInputStream(), path);

                profesor.setFoto(fileName);
            } catch (IOException e) {
                throw new RuntimeException("Error al subir la imagen", e);
            }
        }

        // Cargar facultad completa desde su ID
        Long idFacultad = profesor.getFacultad().getId();
        Facultad facultadCompleta = facultadService.buscarPorId(idFacultad)
                                    .orElseThrow(() -> new RuntimeException("Facultad no encontrada"));
        profesor.setFacultad(facultadCompleta);

        profesorService.guardar(profesor);
        return "redirect:/profesores";
    }

    @GetMapping("/editar/{id}")
    public String editarProfesor(@PathVariable("id") Long id, Model model) {
        Profesor profesor = profesorService.obtenerPorId(id)
            .orElseThrow(() -> new RuntimeException("Profesor no encontrado"));

        LOG.info("Fecha de alta en editar: " + profesor.getFechaAlta());

        model.addAttribute("profesor", profesor);
        model.addAttribute("facultades", facultadService.listar());
        model.addAttribute("generos", Genero.values());

        return "profesores/altaModificacionProfesores";
    }

    @GetMapping("/eliminar/{idProfesor}")
    public String eliminarProfesor(@PathVariable("idProfesor") Long id) {
        profesorService.eliminar(id);
        LOG.info("Profesor eliminado con ID: " + id);
        return "redirect:/profesores";
    }

    @GetMapping("/detalles/{id}")
    public String detallesProfesor(@PathVariable Long id, Model model) {
        Profesor profesor = profesorService.obtenerPorId(id)
            .orElseThrow(() -> new RuntimeException("Profesor no encontrado"));

        model.addAttribute("profesor", profesor);
        return "profesores/detallesProfesor";
    }

}
