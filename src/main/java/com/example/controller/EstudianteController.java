package com.example.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.entities.Email;
import com.example.entities.Estudiante;
import com.example.entities.Facultad;
import com.example.entities.Telefono;
import com.example.services.EmailService;
import com.example.services.EstudianteService;
import com.example.services.FacultadService;
import com.example.services.TelefonoService;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/estudiantes")
@RequiredArgsConstructor
public class EstudianteController {

    private static final Logger LOG = Logger.getLogger("EstudianteController");

    private final EstudianteService estudianteService;
    private final FacultadService facultadService;
    private final EmailService emailService;
    private final TelefonoService telefonoService;

    @PostConstruct
    public void inicializarFacultades() {
        if (facultadService.listar().isEmpty()) {
            facultadService.guardar(Facultad.builder().nombre("MEDICINA").build());
            facultadService.guardar(Facultad.builder().nombre("INFORMATICA").build());
            facultadService.guardar(Facultad.builder().nombre("CONTABILIDAD").build());
            facultadService.guardar(Facultad.builder().nombre("INGENIERIA").build());
        }
    }


    @GetMapping("/lista")
    public String listarEstudiantes(Model model) {
        model.addAttribute("estudiantes", estudianteService.listar());
        return "estudiantes/lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        Estudiante estudiante = new Estudiante();
        // Inicializa con un teléfono y un correo vacíos para que Thymeleaf renderice un input cada uno
        estudiante.setTelefonos(new ArrayList<>(List.of(new Telefono())));
        estudiante.setCorreos(new ArrayList<>(List.of(new Email())));
        model.addAttribute("estudiante", estudiante);
        model.addAttribute("facultades", facultadService.listar());
        return "estudiantes/formulario";
    }

    @PostMapping("/guardar")
    public String guardarEstudiante(
        @ModelAttribute Estudiante estudiante,
        @RequestParam("archivoFoto") MultipartFile archivoFoto,
        RedirectAttributes redirectAttributes
    ) {
        try {
            if (!archivoFoto.isEmpty()) {
                String nombreArchivo = UUID.randomUUID() + "_" + archivoFoto.getOriginalFilename();
                Path ruta = Paths.get("src/main/resources/static/uploads").resolve(nombreArchivo);
                Files.createDirectories(ruta.getParent());
                Files.copy(archivoFoto.getInputStream(), ruta, StandardCopyOption.REPLACE_EXISTING);
                estudiante.setFoto(nombreArchivo);
            }

            Estudiante estudianteGuardado = estudianteService.guardar(estudiante);

            for (Telefono tel : estudiante.getTelefonos()) {
                tel.setEstudiante(estudianteGuardado);
                telefonoService.guardar(tel);
            }

            for (Email email : estudiante.getCorreos()) {
                email.setEstudiante(estudianteGuardado);
                emailService.guardar(email);
            }

            redirectAttributes.addFlashAttribute("exito", "Estudiante guardado correctamente");
            return "redirect:/estudiantes/lista";

        } catch (Exception e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Error al guardar estudiante");
            return "redirect:/estudiantes/formulario";
        }
    }

    @GetMapping("/eliminar/{idEstudiante}")
    public String eliminarEstudiante(@PathVariable Long idEstudiante) {
        estudianteService.buscarPorId(idEstudiante).ifPresent(estudiante -> {
            if (estudiante.getFoto() != null) {
                Path path = Paths.get("uploads").resolve(estudiante.getFoto());
                try {
                    Files.deleteIfExists(path);
                } catch (IOException e) {
                    LOG.warning("No se pudo eliminar la foto: " + e.getMessage());
                }
            }
        });

        estudianteService.eliminar(idEstudiante);
        LOG.info("Estudiante eliminado con ID: " + idEstudiante);
        return "redirect:/estudiantes/lista";
    }

    @GetMapping("/detalle/{idEstudiante}")
    public String detalleEstudiante(@PathVariable Long idEstudiante, Model model) {
        Estudiante estudiante = estudianteService.buscarPorId(idEstudiante)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + idEstudiante));

        List<Telefono> telefonos = estudiante.getTelefonos();
        telefonos.forEach(t -> {
            LOG.fine("Teléfono cargado: " + t.getNumero());
        });

        List<Email> correos = estudiante.getCorreos();
        correos.forEach(c -> {
            LOG.fine("Correo cargado: " + c.getDireccion());
        });

        model.addAttribute("estudiante", estudiante);
        return "estudiantes/detalle";
    }

    @GetMapping("/editar/{idEstudiante}")
    public String editarEstudiante(@PathVariable Long idEstudiante, Model model) {
        Estudiante estudiante = estudianteService.buscarPorId(idEstudiante)
            .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + idEstudiante));

        if (estudiante.getTelefonos() == null || estudiante.getTelefonos().isEmpty()) {
            estudiante.setTelefonos(new ArrayList<>(List.of(new Telefono())));
        }
        if (estudiante.getCorreos() == null || estudiante.getCorreos().isEmpty()) {
            estudiante.setCorreos(new ArrayList<>(List.of(new Email())));
        }

        model.addAttribute("estudiante", estudiante);
        model.addAttribute("facultades", facultadService.listar());
        return "estudiantes/formulario";
    }

}
