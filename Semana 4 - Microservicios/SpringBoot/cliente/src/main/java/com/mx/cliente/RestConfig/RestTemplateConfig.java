package com.mx.cliente.RestConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration //anotacion que indica que mi clase es un flujo de configuracion y contiene
//beans para configurar otras clases
public class RestTemplateConfig {

    @Bean
    RestTemplate restTemplate(){
        return new RestTemplate();
    }

    /*RestTemplate es una clase que me permitira ser un cliente HTTTP y hacer peticiones  */
}
