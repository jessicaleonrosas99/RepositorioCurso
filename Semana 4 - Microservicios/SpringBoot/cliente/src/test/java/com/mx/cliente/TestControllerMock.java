package com.mx.cliente;

import static org.hamcrest.CoreMatchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;



@SpringBootTest
@AutoConfigureMockMvc //configura mockmvc para probar controladores
public class TestControllerMock {


    @Autowired
    private MockMvc mockMvc;

    @Test
    void testMockMensajeSaludo() throws Exception{
        this.mockMvc.perform(get("/")) //simulacion de peticion htpp
            .andDo(print()).andExpect(status().isOk()).andExpect(content().string("Hola, mundo"));
            //recibir y comparar con el resultado esperado para que la prueba sea exitosa
    }

}