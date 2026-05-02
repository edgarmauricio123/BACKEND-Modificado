package com.israel.alumnos.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.israel.alumnos.model.Docente;
import com.israel.alumnos.repository.DocenteRepository;

@Service
public class DocenteService {

    @Autowired
    private DocenteRepository docenteRepository;

    // Obtener todos los docentes
    public List<Docente> obtenerTodos() {
        return docenteRepository.findAll();
    }

    // Obtener docente por ID
    public Optional<Docente> obtenerPorId(Long id) {
        return docenteRepository.findById(id);
    }

    // Guardar docente
    public Docente guardarDocente(Docente docente) {
        return docenteRepository.save(docente);
    }

    // Actualizar docente
    public Optional<Docente> actualizarDocente(Long id, Docente docenteDetalles) {
        return docenteRepository.findById(id).map(docenteExistente -> {
            docenteExistente.setNombre(docenteDetalles.getNombre());
            docenteExistente.setApellido(docenteDetalles.getApellido());
            docenteExistente.setEmail(docenteDetalles.getEmail());
            docenteExistente.setTelefono(docenteDetalles.getTelefono());
            docenteExistente.setEspecialidad(docenteDetalles.getEspecialidad());
            docenteExistente.setImagenURL(docenteDetalles.getImagenURL());
            return docenteRepository.save(docenteExistente);
        });
    }

    // Eliminar docente
    public void eliminarDocente(Long id) {
        docenteRepository.deleteById(id);
    }
}