package com.maestria.gestion.hoja_de_vida.Controller;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.maestria.gestion.hoja_de_vida.DTO.response.EstudianteResponseDTO;
import com.maestria.gestion.hoja_de_vida.Service.EstudianteService;

@RestController
@RequestMapping("/api/hoja-vida")
@RequiredArgsConstructor
public class EstudianteController {

    private final EstudianteService estudianteService;

    @GetMapping("/estudiantes/{codigo}")
    public ResponseEntity<EstudianteResponseDTO> buscarPorCodigo(
            @PathVariable String codigo) {

        return ResponseEntity.ok(estudianteService.buscarPorCodigo(codigo));
    }

    @GetMapping("/estudiantes/id/{identificacion}")
    public ResponseEntity<EstudianteResponseDTO> buscarPorIdentificacion(
            @PathVariable long identificacion) {

        return ResponseEntity.ok(estudianteService.buscarPorIdentificacion(identificacion));
    }

   @GetMapping("/estudiantes/buscar")
    public ResponseEntity<List<EstudianteResponseDTO>> buscarPorNombre(
            @RequestParam String nombre) {

        return ResponseEntity.ok(estudianteService.buscarPorNombre(nombre));
    }
}
