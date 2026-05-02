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

import com.israel.alumnos.model.Materia;
import com.israel.alumnos.services.MateriaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/materias")
@CrossOrigin(origins = "http://localhost:5173")
@Tag(name = "Materias", description = "API para la gestión de materias")
public class MateriaController {

    @Autowired
    private MateriaService materiaService;

    @Operation(summary = "Obtener todas las materias")
    @GetMapping
    public List<Materia> traerMaterias() {
        return materiaService.obtenerTodos();
    }

    @Operation(summary = "Obtener materia por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Materia> traerUnaMateria(@PathVariable Long id) {
        Optional<Materia> materia = materiaService.obtenerPorId(id);
        return materia.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Crear nueva materia")
    @PostMapping
    public Materia insertarMateria(@Valid @RequestBody Materia materia) {
        return materiaService.guardarMateria(materia);
    }

    @Operation(summary = "Actualizar materia")
    @PutMapping("/{id}")
    public ResponseEntity<Materia> actualizarMateria(@PathVariable Long id,
                                                     @Valid @RequestBody Materia materia) {
        Optional<Materia> actualizado = materiaService.actualizarMateria(id, materia);
        return actualizado.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Eliminar materia")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMateria(@PathVariable Long id) {
        materiaService.eliminarMateria(id);
        return ResponseEntity.ok().build();
    }
}