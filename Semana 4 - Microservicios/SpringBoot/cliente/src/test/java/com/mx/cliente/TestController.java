package com.mx.cliente;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
//indicar al servidor spring en un puerto aleatorio para evitar conflictos,
//esta atnoacion crea un conexto de prueba completa para la aplicación
public class TestController {

    @LocalServerPort //inyecta el uerto asignado cuando se construya el url
    private int port;

    @Autowired
    TestRestTemplate restTemplate; //inyecta el uerto asginado cuando se construya el url

    @SuppressWarnings("unlikely-arg-type")
    @Test
    void mensajeRetornoSaludo() throws Exception {
        assertThat(this.restTemplate.getForObject("http://localhost:"+port+"/", String.class))
        .contains("Hola, mundo");

    }
}
