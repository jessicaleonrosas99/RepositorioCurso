package com.mx.curso.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.curso.dominio.Usuario;
import com.mx.curso.service.UsuarioServiceImpl;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "http://localhost:4200")
public class UsuarioController {

    @Autowired
    private UsuarioServiceImpl service;

    // LISTAR usuarios
    @GetMapping("/listar")
    public List<Usuario> listar() {
        return service.listar();
    }

    //GUARDAR usuario
    @PostMapping("/guardar")
    public String guardar(@RequestBody Usuario usuario) {
        return service.guardar(usuario);
    }
    // EDITAR usuario
    @PutMapping("/editar")
    public String editar(@RequestBody Usuario usuario) {
        return service.editar(usuario);
    }

    // ELIMINAR usuario
    @DeleteMapping("/eliminar/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }

    //BUSCAR usuario por ID (ESTE ES EL QUE TE FALTA)
    @GetMapping("/buscar/{id}")
    public Usuario buscar(@PathVariable Integer id) {
        return service.buscar(id);
    }
}
