package com.maestria.gestion.hoja_de_vida.Service;

import java.util.List;

import com.maestria.gestion.hoja_de_vida.DTO.response.EstudianteResponseDTO;

public interface EstudianteService {

    List<EstudianteResponseDTO> listar();

    List<EstudianteResponseDTO> buscar(String valor);

    /* 
    EstudianteResponseDTO buscarPorCodigo(String codigo);

    EstudianteResponseDTO buscarPorIdentificacion(String identificacion);

    List<EstudianteResponseDTO> buscarPorNombre(String nombre);*/
}
