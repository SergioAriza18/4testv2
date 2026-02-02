package com.maestria.gestion.hoja_de_vida.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/health")
    public String health() {
        return "ms-gestion-hoja-de-vida OK";
    }
}
