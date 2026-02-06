package com.example.desafio.Repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.desafio.Model.EstudianteModel;

@Repository
public class EstudianteRepository {
    private List<EstudianteModel> estudiantes = new ArrayList<>();

    public List<EstudianteModel> findAll() {
        return estudiantes;
    }

    public void save(EstudianteModel estudiante) {
        estudiantes.add(estudiante);
    }

    public boolean existsById(Long id) {
        return estudiantes.stream().anyMatch(e -> e.getId().equals(id));
    }
}
