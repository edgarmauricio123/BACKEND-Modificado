package com.israel.alumnos.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.israel.alumnos.model.Docente;
import com.israel.alumnos.services.DocenteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/docentes")
@CrossOrigin(origins = "http://localhost:5173")
@Tag(name = "Docentes", description = "API para la gestión de docentes del Instituto")

public class DocenteController {

    @Autowired
    private DocenteService docenteService;

    @Operation(summary = "Obtener todos los docentes", description = "Devuelve una lista completa de los docentes registrados.")
    @GetMapping("/traer-docentes")
    public List<Docente> traerDocentes() {
        return docenteService.obtenerTodos();
    }

    @Operation(summary = "Buscar docente por ID", description = "Devuelve los datos de un docente según su ID.")
    @GetMapping("/traer-docente/{id}")
    public ResponseEntity<Docente> traerUnDocente(@PathVariable Long id) {
        Optional<Docente> docente = docenteService.obtenerPorId(id);
        return docente.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Registrar un nuevo docente", description = "Guarda un docente en la base de datos validando sus datos.")
    @PostMapping("/insertar-docentes")
    public Docente insertarDocente(@Valid @RequestBody Docente docente) {
        return docenteService.guardarDocente(docente);
    }

    @Operation(summary = "Actualizar datos del docente", description = "Actualiza la información de un docente existente.")
    @PutMapping("/editar-docentes/{id}")
    public ResponseEntity<Docente> actualizarDocente(@PathVariable Long id, @Valid @RequestBody Docente docente) {
        Optional<Docente> actualizado = docenteService.actualizarDocente(id, docente);
        return actualizado.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Eliminar docente", description = "Elimina un docente por su ID.")
    @DeleteMapping("/eliminar-docentes/{id}")
    public ResponseEntity<Void> eliminarDocente(@PathVariable Long id) {
        docenteService.eliminarDocente(id);
        return ResponseEntity.ok().build();
    }
}