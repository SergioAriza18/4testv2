package com.maestria.gestion.hoja_de_vida.Controller;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.maestria.gestion.hoja_de_vida.DTO.response.EstudianteResponseDTO;
import com.maestria.gestion.hoja_de_vida.Service.EstudianteService;

@RestController
@RequestMapping("/api/hoja-vida/estudiantes")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class EstudianteController {

    private final EstudianteService estudianteService;

    @GetMapping
    public ResponseEntity<List<EstudianteResponseDTO>> listar() {
        return ResponseEntity.ok(estudianteService.listar());
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<EstudianteResponseDTO>> buscar(
            @RequestParam String valor) {

        return ResponseEntity.ok(estudianteService.buscar(valor));
    }

    /*
     * @GetMapping("/codigo/{codigo}")
     * public ResponseEntity<EstudianteResponseDTO> buscarPorCodigo(
     * 
     * @PathVariable String codigo) {
     * 
     * return ResponseEntity.ok(estudianteService.buscarPorCodigo(codigo));
     * }
     * 
     * @GetMapping("/identificacion/{identificacion}")
     * public ResponseEntity<EstudianteResponseDTO> buscarPorIdentificacion(
     * 
     * @PathVariable String identificacion) {
     * 
     * return
     * ResponseEntity.ok(estudianteService.buscarPorIdentificacion(identificacion));
     * }
     * 
     * @GetMapping("/buscar")
     * public ResponseEntity<List<EstudianteResponseDTO>> buscarPorNombre(
     * 
     * @RequestParam String nombre) {
     * 
     * List<EstudianteResponseDTO> resultado =
     * estudianteService.buscarPorNombre(nombre);
     * 
     * return ResponseEntity.ok(resultado);
     * }
     */
}
