package com.maestria.gestion.hoja_de_vida.DTO.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InvestigacionDTO {

    private List<AsignaturaCursadaDTO> asignaturas;
    private List<PasantiaInvestigacionDTO> pasantias;
    private List<PublicacionInvestigacionDTO> publicaciones;
}
