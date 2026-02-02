package com.maestria.gestion.hoja_de_vida.Service;

import java.util.List;

import com.maestria.gestion.hoja_de_vida.DTO.response.EstudianteResponseDTO;

public interface EstudianteService {

    EstudianteResponseDTO buscarPorCodigo(String codigo);

    EstudianteResponseDTO buscarPorIdentificacion(long identificacion);

    List<EstudianteResponseDTO> buscarPorNombre(String nombre);
}
