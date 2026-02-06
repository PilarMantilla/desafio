package com.example.desafio.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.desafio.Model.EstudianteModel;
import com.example.desafio.Repository.EstudianteRepository;

@Service
public class EstudianteService {
    @Autowired
    private EstudianteRepository estudianteRepository;

    public List<EstudianteModel> getAllEstudiantes() {
        return estudianteRepository.findAll();
    }

    public void registerEstudiante(EstudianteModel estudiante) {
        if (estudianteRepository.existsById(estudiante.getId())) {
            throw new IllegalArgumentException("Ya existe un estudiante con el ID: " + estudiante.getId());
        }
        estudianteRepository.save(estudiante);
    }
}
