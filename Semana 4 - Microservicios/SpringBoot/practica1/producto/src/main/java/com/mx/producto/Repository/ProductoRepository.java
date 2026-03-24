package com.mx.producto.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.producto.Entity.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto,Integer>{

    // Verifica si ya existe un producto con ese nombre
    boolean existsByNombre(String nombre);

     // Busca un producto por nombre
    Optional<Producto> findByNombre(String nombre); 

}
