package com.israel.alumnos.model;

import java.util.List;
import java.util.ArrayList;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import lombok.*;

import com.israel.alumnos.model.Materia;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Alumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El número de control es obligatorio")
    @Size(min = 8, max = 10, message = "El número de control debe tener entre 8 y 10 caracteres")
    private String numeroControl;

    @NotBlank(message = "El nombre no puede estar vacío")
    private String nombre;

    @NotBlank(message = "El apellido no puede estar vacío")
    private String apellido;

    @NotBlank(message = "El teléfono es obligatorio")
    @Pattern(regexp = "^\\d{10}$", message = "El teléfono debe ser de exactamente 10 dígitos numéricos")
    private String telefono;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El formato del correo electrónico no es válido")
    private String email;

    @NotBlank(message = "La carrera es obligatoria")
    private String carrera;

    private String imagenURL;

    @ManyToMany
    @JoinTable(
        name = "carga_academica",
        joinColumns = @JoinColumn(name = "alumno_id"),
        inverseJoinColumns = @JoinColumn(name = "materia_id")
    )
    private List<Materia> materias = new ArrayList<>();
}