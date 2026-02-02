package com.maestria.gestion.hoja_de_vida.Service.impl;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.stereotype.Service;

import com.maestria.gestion.hoja_de_vida.DTO.response.EstudianteResponseDTO;
import com.maestria.gestion.hoja_de_vida.Mapper.EstudianteMapper;
import com.maestria.gestion.hoja_de_vida.Repository.EstudianteRepository;
import com.maestria.gestion.hoja_de_vida.Service.EstudianteService;

@Service
@RequiredArgsConstructor
public class EstudianteServiceImpl implements EstudianteService {

    private final EstudianteRepository estudianteRepository;

    @Override
    public List<EstudianteResponseDTO> listar() {
        return estudianteRepository.findAll()
                .stream()
                .map(EstudianteMapper::toResponseDTO)
                .toList();
    }

    @Override
    public List<EstudianteResponseDTO> buscar(String valor) {

        String criterio = valor.trim();

        if (criterio.isEmpty()) {
            return List.of();
        }

        // 1. Buscar por código
        var porCodigo = estudianteRepository.findByCodigo(criterio);
        if (porCodigo.isPresent()) {
            return List.of(EstudianteMapper.toResponseDTO(porCodigo.get()));
        }

        // 2. Buscar por identificación
        var porIdentificacion = estudianteRepository.findByPersonaIdentificacion(criterio);
        if (porIdentificacion.isPresent()) {
            return List.of(EstudianteMapper.toResponseDTO(porIdentificacion.get()));
        }

        // 3. Buscar por nombre
        return estudianteRepository
                .findByPersonaNombreStartingWithIgnoreCase(criterio)
                .stream()
                .map(EstudianteMapper::toResponseDTO)
                .toList();
    }

    /*
     * @Override
     * public EstudianteResponseDTO buscarPorCodigo(String codigo) {
     * 
     * Estudiante estudiante = estudianteRepository
     * .findByCodigo(codigo)
     * .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));
     * 
     * return EstudianteMapper.toResponseDTO(estudiante);
     * }
     * 
     * @Override
     * public EstudianteResponseDTO buscarPorIdentificacion(String identificacion) {
     * 
     * Estudiante estudiante = estudianteRepository
     * .findByPersonaIdentificacion(identificacion)
     * .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));
     * 
     * return EstudianteMapper.toResponseDTO(estudiante);
     * }
     * 
     * @Override
     * public List<EstudianteResponseDTO> buscarPorNombre(String nombre) {
     * 
     * List<Estudiante> estudiantes =
     * estudianteRepository.findByPersonaNombreStartingWithIgnoreCase(nombre);
     * 
     * if (estudiantes.isEmpty()) {
     * throw new RuntimeException("No se encontraron estudiantes");
     * }
     * 
     * return estudiantes.stream()
     * .map(EstudianteMapper::toResponseDTO)
     * .toList();
     * }
     */
}
