package com.mx.padrehijo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mx.padrehijo.Dominio.Hijo;
import java.util.List;


@Repository
public interface IHijoRepository extends JpaRepository<Hijo, Integer>{

    //Jpa Repository me permite hacer consultas personalizadas en sql usando @Query

    @Query("SELECT h FROM Hijo h WHERE UPPER(h.hobbie) = UPPER(:hobbie)") //UPPER es para convertir el hobbie y el parametro en mayusculas
    public List<Hijo> findByHobbie(@Param("hobbie") String hobbie);

}
