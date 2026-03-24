package com.mx.cliente.Handlers;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.cliente.Entity.Cliente;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente,Integer>{
    boolean existsByEmail(String email);

    Optional<Cliente> findByEmail(String email);

}
