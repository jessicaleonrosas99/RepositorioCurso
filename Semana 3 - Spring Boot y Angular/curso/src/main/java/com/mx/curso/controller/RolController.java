package com.mx.curso.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.curso.dominio.Rol;
import com.mx.curso.service.IRolService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/roles")
@CrossOrigin
public class RolController {

    @Autowired
    private IRolService service;

    //GUARDAR ROL
    @PostMapping("/guardar")
    public String guardar(@RequestBody Rol rol) {
        return service.guardar(rol);
    }

    //LISTAR ROLES
    @GetMapping("/listar")
    public List<Rol> listar() {
        return service.listar();
    }

    //ELIMINAR ROL
    @DeleteMapping("/eliminar/{id}")
    public void eliminar(@PathVariable Integer id){
        service.eliminar(id);
    }
    
    
}
