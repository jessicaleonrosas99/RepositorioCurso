package com.mx.Computadora.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Computadora.Dominio.Computadora;
import com.mx.Computadora.Service.ComputadoraImplementacion;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController //gestiona y retorna las respuestas http
@RequestMapping(path = "/api/Computadora") //asigna una url un metodo o una clase que contiene metodos
@CrossOrigin("*") //ayuda a configurar que dominios si pueden hacer peticiones a mi clase de controlador
public class ComputadoraController {

    @Autowired
    private ComputadoraImplementacion service;

    /*URL 
    http://localhost:8002/api/Computadora */

    //listar: http://localhost:8002/api/Computadora/listar
    @GetMapping(path = "listar")
    public List<Computadora> listar(){
        return service.read();
    }

    //guardar: http://localhost:8002/api/Computadora/guardar
    @PostMapping(path = "guardar")
    public void guardar(@RequestBody Computadora computadora){
        service.create(computadora);
    }

    //editar: //listar: http://localhost:8002/api/Computadora/editar
    @PutMapping(path = "editar")
    public void editar(@RequestBody Computadora computadora){
        service.update(computadora);
    }

    //eliminar: //listar: http://localhost:8002/api/Computadora/delete
    @DeleteMapping(path="delete")
    public void eliminar(@RequestBody Computadora computadora){
        service.delete(computadora);
    }
    //buscar: //listar: http://localhost:8002/api/Computadora/buscar
    @PostMapping(path = "buscar")
    public Computadora buscar(@RequestBody Computadora computadora){
        return service.find(computadora);
    }
}
