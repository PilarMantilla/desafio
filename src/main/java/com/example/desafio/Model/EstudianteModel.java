package com.example.desafio.Model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EstudianteModel {
    private Long id;
    private String nombre;
    private String carrera;
}