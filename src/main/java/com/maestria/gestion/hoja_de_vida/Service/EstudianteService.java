package com.maestria.gestion.hoja_de_vida.Service;

import java.util.List;

import com.maestria.gestion.hoja_de_vida.DTO.response.EstudianteResponseDTO;
import com.maestria.gestion.hoja_de_vida.DTO.response.HistoriaAcademicaResponseDTO;

public interface EstudianteService {

    List<EstudianteResponseDTO> listar();

    List<EstudianteResponseDTO> buscar(String valor);

    HistoriaAcademicaResponseDTO obtenerHistoriaAcademica(String codigo);
}
