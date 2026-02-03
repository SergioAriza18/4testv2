package com.maestria.gestion.hoja_de_vida.DTO.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PracticaDocenteDTO {

    private Integer creditosAsignados;
    private String acta;
    private Integer numeroActividades;
}
