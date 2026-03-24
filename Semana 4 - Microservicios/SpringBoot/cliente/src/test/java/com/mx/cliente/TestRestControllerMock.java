package com.mx.cliente;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

import java.util.List;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mx.cliente.Controller.ClienteContoller;
import com.mx.cliente.DTOs.clienteRequest;
import com.mx.cliente.DTOs.clienteResponse;
import com.mx.cliente.Entity.Cliente;
import com.mx.cliente.Service.ClienteService;

@WebMvcTest(ClienteContoller.class) //prueba el controller
public class TestRestControllerMock { 

    @Autowired
    private MockMvc mockMvc; //Simula peticiones HTTP

    @MockitoBean
    private ClienteService service; //Simula el service

    @Test
    void testListarClientes() throws Exception{
        //crear objetos simulados
        Cliente cl1 = new Cliente(1, "Gabriel", "Jimenez", "gJimenez@gmail.com", "4345242399", "Av Libertadores", "Centro", "5454", null);
        Cliente cl2 = new Cliente(2, "Jesus", "Mendez", "jMendez@gmail.com", "4123213876", "Calle Mariposas", "Las Gaviotas", "645", null);

        List<Cliente> clientes = List.of(cl1, cl2);

        //Convertimos entidades a DTO (respuesta)
        List<clienteResponse> clientesResponse = clientes.stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    

        //simulacion: el ClienteService nos devulve la lista de clientes
        when(service.readClientes()).thenReturn(clientesResponse);

        //Convertimos a JSON para comparar la respuesta
        ObjectMapper objectMapper = new ObjectMapper();
        String listaJson = objectMapper.writeValueAsString(clientesResponse);

        //realizar la peticion al endpoint de listar
        this.mockMvc.perform(get("/Cliente"))
        .andDo(print()) //imprimir en consola la lista de clientes
        .andExpect(status().isOk()) //verifica que el estatus sea 200
        .andExpect(content().json(listaJson)); //verifica que la rersuesta en json sea la esperada
        
    }

    //GUARDAR
    @Test
    void testGuardarCliente() throws Exception {

        //DTO de entrada (lo que envía el cliente)
        clienteRequest request = new clienteRequest();
        request.setNombre("Carlos");
        request.setApellido("Lopez");
        request.setEmail("cLopez@gmail.com");
        request.setTelefono("5512345678");
        request.setCalle("Libertadores");
        request.setColonia("Centro");
        request.setNumero("10");

        //DTO de salida (lo que devuelve el sistema)
        clienteResponse response = clienteResponse.builder()
                .idCliente(1)
                .nombre("Carlos")
                .apellido("Lopez")
                .email("cLopez@gmail.com")
                .telefono("5512345678")
                .calle("Libertadores")
                .colonia("Centro")
                .numero("10")
                .build();

        //Simulamos el guardado
        when(service.createCliente(any())).thenReturn(response);
        //Cuando alguien llame a service.createCliente(...), devuelve response

        //Convertimos request a JSON
        ObjectMapper objectMapper = new ObjectMapper();
        String json = objectMapper.writeValueAsString(request);

        //realizar la peticion al endpoint de guardar
        mockMvc.perform(post("/Cliente") //ejecuta una peticion HTTP simulada,metodo post y url
            .contentType("application/json") //envia datos en formato JSON
            .content(json)) //cuerpo de la peticion json
            .andDo(print()) //imprime en consola
            .andExpect(status().isCreated()); //valida que la respuesta sea 201
    }

    //EDITAR
    @Test
    void testActualizarCliente() throws Exception {

        //DTO de entrada
        clienteRequest request = new clienteRequest();
        request.setNombre("Carlos");
        request.setApellido("Lopez");
        request.setEmail("cLopez@gmail.com");
        request.setTelefono("5512345678");
        request.setCalle("Libertadores");
        request.setColonia("Centro");
        request.setNumero("10");

        //DTO de salida
        clienteResponse response = clienteResponse.builder()
                .idCliente(1)
                .nombre("Carlos")
                .apellido("Lopez")
                .email("cLopez@gmail.com")
                .telefono("5512345678")
                .calle("Libertadores")
                .colonia("Centro")
                .numero("10")
                .build();

        // eq(1) → valida que el id sea 1
        // any() → cualquier objeto request
        when(service.updateCliente(eq(1), any())).thenReturn(response);

        //Convertimos request a JSON
        ObjectMapper objectMapper = new ObjectMapper();
        String json = objectMapper.writeValueAsString(request);

        //realizar la peticion al endpoint de editar
        mockMvc.perform(put("/Cliente/1")
                .contentType("application/json")
                .content(json))
                .andDo(print())
                .andExpect(status().isOk());
    }

    //BUSCAR POR ID
    @Test
    void testBuscarClientePorId() throws Exception {

        //crear objeto simulado
        Cliente cliente = new Cliente(1, "Gabriel", "Jimenez", "gJimenez@gmail.com", "43452423", "Av. Libertadores", "Centro", "5454", null);

        //Convertimos entidades a DTO (respuesta)
        clienteResponse response = mapToResponse(cliente);

        //Simulamos búsqueda por id
        when(service.findCliente(1)).thenReturn(response);

        //Convertimos request a JSON
        ObjectMapper objectMapper = new ObjectMapper();
        String json = objectMapper.writeValueAsString(response);

        //realizar la peticion al endpoint de buscar por id
        mockMvc.perform(get("/Cliente/1"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().json(json));
    }

    //ELIMINAR
    @Test
    void testEliminarCliente() throws Exception {
        // Simula que no pasa nada al eliminar
        doNothing().when(service).deleteCliente(1);

        //realizar la peticion al endpoint de eliminar
        mockMvc.perform(delete("/Cliente/1")) //ejecuta la peticion
                .andDo(print()) //imprime en consola
                .andExpect(status().isAccepted()); //valida que la respuesta sea 201
    }

    //MAPEO, Convierte entidad Cliente a DTO clienteResponse
    private clienteResponse mapToResponse(Cliente cliente) {
        return clienteResponse.builder()
                .idCliente(cliente.getIdCliente())
                .nombre(cliente.getNombre())
                .apellido(cliente.getApellido())
                .email(cliente.getEmail())
                .telefono(cliente.getTelefono())
                .calle(cliente.getCalle())
                .colonia(cliente.getColonia())
                .numero(cliente.getNumero())
                .build();
    }
}
