package com.mx.padrehijo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mx.padrehijo.Dominio.Hijo;

@Repository
public interface IHijoRepository extends JpaRepository<Hijo,Integer>{
//Jpa Repository me permite hacer consultas personalizadas en sql usando @Query

@Query("SELECT h FROM Hijo h WHERE(h.hobbie) = UPPER(:hobbie)")
//UPPER para que las convierta en mayusculas
public List finByHobbie(@Param("hobbie") String hobbie);
}

