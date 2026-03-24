package com.mx.Cliente.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Cliente.Dominio.Cliente;
import com.mx.Cliente.Service.ClienteImplementacion;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController //indica que esta es la clase de webServices y que gestionara el protocolo
//http y retornar respuestas http
@RequestMapping(path = "/api/Clientes") //asigna una url un metodo o una clase que contiene metodos, en este caso, todos
//mis metodos llevara el endpoint de /api/Clientes
@CrossOrigin("*") //por defecto mis rutas vienen protegidas y la anotacion de @CrossOrigin me ayuda a configurar que dominios
//si pueden hacer peticiones a mi clase de controlador
public class ClienteController {

    @Autowired
    private ClienteImplementacion service;

    /*URL
    protocolo://host:puerto/path
    http://localhost:8001/api/Clientes */

    //listar: http://localhost:8001/api/Clientes/listar
    @GetMapping(path = "listar")
    public List<Cliente> listar(){
        return service.read();
    }
    
    //guardar -> http://localhost:8001/api/Clientes/guardar
    @PostMapping(path = "guardar")
   public void guardar(@RequestBody Cliente cliente){
    service.create(cliente);
   }
        
    //editar -> http://localhost:8001/api/Clientes/editar
    @PutMapping(path = "editar")
    public void editar(@RequestBody Cliente cliente){
        service.update(cliente);
    }
    //eliminar -> http://localhost:8001/api/Clientes/eliminar
    @DeleteMapping(path = "delete")
    public void eliminar(@RequestBody Cliente cliente){
        service.delete(cliente);
    }
    //buscar -> http://localhost:8001/api/Clientes/buscar
    @PostMapping(path = "buscar")
    public Cliente buscar(@RequestBody Cliente cliente){
        return service.find(cliente);
    }
    
}
    
