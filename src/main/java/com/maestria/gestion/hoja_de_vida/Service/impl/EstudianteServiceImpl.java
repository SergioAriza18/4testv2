package com.maestria.gestion.hoja_de_vida.Service.impl;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.stereotype.Service;

import com.maestria.gestion.hoja_de_vida.DTO.response.AsignaturaCursadaDTO;
import com.maestria.gestion.hoja_de_vida.DTO.response.EstudianteResponseDTO;
import com.maestria.gestion.hoja_de_vida.DTO.response.HistoriaAcademicaResponseDTO;
import com.maestria.gestion.hoja_de_vida.DTO.response.InvestigacionDTO;
import com.maestria.gestion.hoja_de_vida.DTO.response.ComplementacionDTO;
import com.maestria.gestion.hoja_de_vida.DTO.response.PasantiaInvestigacionDTO;
import com.maestria.gestion.hoja_de_vida.DTO.response.PracticaDocenteDTO;
import com.maestria.gestion.hoja_de_vida.DTO.response.PublicacionInvestigacionDTO;
import com.maestria.gestion.hoja_de_vida.Mapper.EstudianteMapper;
import com.maestria.gestion.hoja_de_vida.Repository.EstudianteRepository;
import com.maestria.gestion.hoja_de_vida.Service.EstudianteService;

import java.time.LocalDate;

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

    @Override
    public HistoriaAcademicaResponseDTO obtenerHistoriaAcademica(String codigo) {

        // Datos de prueba
        var fundamentacion = List.of(
                AsignaturaCursadaDTO.builder()
                        .periodoCursado("2024-1")
                        .codigoMateria("MAT-501")
                        .nombreMateria("Fundamentos de Investigacion")
                        .creditos(3)
                        .notaDefinitiva(4.2)
                        .build(),
                AsignaturaCursadaDTO.builder()
                        .periodoCursado("2024-2")
                        .codigoMateria("MAT-502")
                        .nombreMateria("Metodologia de la Investigacion")
                        .creditos(3)
                        .notaDefinitiva(4.5)
                        .build());

        var electivas = List.of(
                AsignaturaCursadaDTO.builder()
                        .periodoCursado("2024-2")
                        .codigoMateria("ELC-610")
                        .nombreMateria("Analitica de Datos")
                        .creditos(2)
                        .notaDefinitiva(4.0)
                        .build());

        var investigacionAsignaturas = List.of(
                AsignaturaCursadaDTO.builder()
                        .periodoCursado("2025-1")
                        .codigoMateria("INV-701")
                        .nombreMateria("Seminario de Investigacion I")
                        .creditos(4)
                        .notaDefinitiva(4.7)
                        .build());

        var pasantias = List.of(
                PasantiaInvestigacionDTO.builder()
                        .creditosAsignados(4)
                        .acta("ACT-2025-014")
                        .fechaInicio(LocalDate.of(2025, 2, 1))
                        .fechaFin(LocalDate.of(2025, 6, 30))
                        .pais("Colombia")
                        .ciudad("Bogota")
                        .universidad("Universidad Nacional")
                        .build());

        var publicaciones = List.of(
                PublicacionInvestigacionDTO.builder()
                        .creditosAsignados(2)
                        .acta("ACT-2025-022")
                        .nombrePublicacion("Articulo sobre Vision Computacional")
                        .tipoPublicacion("Revista")
                        .fechaAceptacion(LocalDate.of(2025, 8, 15))
                        .build());

        var investigacion = InvestigacionDTO.builder()
                .asignaturas(investigacionAsignaturas)
                .pasantias(pasantias)
                .publicaciones(publicaciones)
                .build();

        var practicaDocente = PracticaDocenteDTO.builder()
                .creditosAsignados(2)
                .acta("ACT-2025-030")
                .numeroActividades(5)
                .build();

        var competenciasEmpresariales = List.of(
                AsignaturaCursadaDTO.builder()
                        .periodoCursado("2025-2")
                        .codigoMateria("EMP-520")
                        .nombreMateria("Competencias Empresariales")
                        .creditos(2)
                        .notaDefinitiva(4.3)
                        .build());

        var complementacion = ComplementacionDTO.builder()
                .practicaDocente(practicaDocente)
                .competenciasEmpresariales(competenciasEmpresariales)
                .build();

        return HistoriaAcademicaResponseDTO.builder()
                .codigoEstudiante(codigo)
                .fundamentacion(fundamentacion)
                .electivas(electivas)
                .investigacion(investigacion)
                .complementacion(complementacion)
                .build();
    }

}
