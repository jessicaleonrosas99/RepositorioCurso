package com.mx.Computadora.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.mx.Computadora.Dominio.Computadora;

@Repository //Indica que esta clase es un repositorio y contiene configuración que puede ayudar a configurar otra clase
public interface IComputadoraRepository extends CrudRepository<Computadora,Integer>{

}
