package com.mx.curso.service;

import java.util.List;

import com.mx.curso.dominio.Rol;

public interface IRolService {

    public String guardar(Rol rol);

    public List<Rol> listar();

    public void eliminar(Integer id);

}
