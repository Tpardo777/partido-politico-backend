package com.partido.adapter.rest.config;



import com.partido.core.port.PartidoPoliticoRepositoryPort;
import com.partido.core.services.CrearPartidoService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class BeanConfig {

    @Bean
    public CrearPartidoService crearPartidoService(PartidoPoliticoRepositoryPort port) {
        return new CrearPartidoService(port);
    }
}
