package com.example.clientepedido.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.clientepedido.Dominio.Cliente;

public interface IClienteRepository extends JpaRepository<Cliente,Integer>{

    public boolean existsByNombreAndCiudadIgnoreCase(String nombre,String ciudad); //sirve para verificar si ya existe un registro en la base de datos con ciertos valores.
    public Cliente findByNombre(String nombre); //busca un registro en la base de datos por el campo nombre
}
