package com.mx.curso.service;

import java.util.List;

import com.mx.curso.dominio.Usuario;

public interface IUsuarioService {
    
    public String guardar(Usuario usuario);

    public List<Usuario> listar();

    public Usuario buscar(Integer id);

    public void eliminar(Integer id);

    public String editar(Usuario usuario);
    
}

