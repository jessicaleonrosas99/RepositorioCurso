package com.mx.pedidos.RestConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestConfig {

    @Bean //ndica que este método crea un objeto que Spring va a guardar en su contenedor
    public RestTemplate restTemplate(){
        return new RestTemplate();
        //clase que permite hacer peticiones HTTP a otros microservicios
    }
}
