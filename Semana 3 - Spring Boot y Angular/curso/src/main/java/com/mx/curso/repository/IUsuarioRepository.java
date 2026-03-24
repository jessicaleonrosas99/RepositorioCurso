package com.mx.curso.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.curso.dominio.Usuario;

public interface IUsuarioRepository extends JpaRepository<Usuario,Integer>{

    Optional<Usuario> findByNombreAndApp(String nombre, String app);
}
