package com.maestria.gestion.hoja_de_vida.Service.impl;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.stereotype.Service;

import com.maestria.gestion.hoja_de_vida.DTO.response.EstudianteResponseDTO;
import com.maestria.gestion.hoja_de_vida.Mapper.EstudianteMapper;
import com.maestria.gestion.hoja_de_vida.Repository.EstudianteRepository;
import com.maestria.gestion.hoja_de_vida.Service.EstudianteService;
import com.maestria.gestion.hoja_de_vida.domain.Estudiante;
import com.maestria.gestion.hoja_de_vida.domain.Persona;

@Service
@RequiredArgsConstructor
public class EstudianteServiceImpl implements EstudianteService {

    private final EstudianteRepository estudianteRepository;

    @Override
    public EstudianteResponseDTO buscarPorCodigo(String codigo) {
        Estudiante estudiante = estudianteRepository.findByCodigo(codigo)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));

        return EstudianteMapper.toResponseDTO(estudiante);
    }

    public EstudianteResponseDTO buscarPorIdentificacion(long identificacion) {

        return estudianteRepository
                .findByPersonaIdentificacion(identificacion)
                .map(this::toDTO)
                .orElseThrow(() ->
                        new RuntimeException("Estudiante no encontrado"));
    }

    private EstudianteResponseDTO toDTO(Estudiante e) {
        return EstudianteResponseDTO.builder()
                .codigo(e.getCodigo())
                .nombre(e.getPersona().getNombre())
                .apellido(e.getPersona().getApellido())
                .tipoIdentificacion(e.getPersona().getTipoIdentificacion())
                .identificacion(e.getPersona().getIdentificacion())
                .build();
    }

   @Override
    public List<EstudianteResponseDTO> buscarPorNombre(String nombre) {

        return estudianteRepository
                .findByPersonaNombreStartingWithIgnoreCase(nombre)
                .stream()
                .map(estudiante -> {

                    Persona persona = estudiante.getPersona();

                    return EstudianteResponseDTO.builder()
                            .codigo(estudiante.getCodigo())
                            .nombre(persona.getNombre())
                            .apellido(persona.getApellido())
                            .tipoIdentificacion(persona.getTipoIdentificacion())
                            .identificacion(persona.getIdentificacion())
                            .build();
                })
                .toList();
    }

}
