package com.mx.padrehijo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.padrehijo.Dominio.Padre;

@Repository //es una clase que contiene un flujo de configuracion en donde se puede hacer una clase por medio de inyecciones
public interface IPadreRepository extends JpaRepository<Padre,Integer>{ //jpa nos permite hacer el crud y querys personalizadas

    public boolean existsByNombreAndApellidoIgnoreCase(String nombre, String apellido);
    public Padre finByNombre(String nombre); //retorna el nombre del padre, con findbynombre puedo personalizar en este caso nombre
}
