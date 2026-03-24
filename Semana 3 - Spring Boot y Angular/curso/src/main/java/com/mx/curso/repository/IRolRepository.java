package com.mx.curso.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.curso.dominio.Rol;

public interface IRolRepository extends JpaRepository<Rol,Integer> {
 
    Optional<Rol> findByPrivilegio(String privilegio); //Si el rol ya existe evita duplicar roles
    //Optional<Rol> el método puede devolver un rol o nada.
    //findByPrivilegio busca un rol donde el campo privilegio sea igual al valor enviado.
}
