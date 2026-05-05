package com.centroequinoterapias.api.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class AppConstants {

    @Value("${app.backend-url}")
    private String backendUrl;

    public String getBackendUrl() {
        return backendUrl;
    }
}


// @Autowired
// private AppConstants appConstants; // Spring "inyecta" la clase aquí con los valores ya cargados