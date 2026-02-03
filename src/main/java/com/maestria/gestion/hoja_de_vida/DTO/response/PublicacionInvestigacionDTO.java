package com.maestria.gestion.hoja_de_vida.DTO.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PublicacionInvestigacionDTO {

    private Integer creditosAsignados;
    private String acta;
    private String nombrePublicacion;
    private String tipoPublicacion;
    private LocalDate fechaAceptacion;
}
