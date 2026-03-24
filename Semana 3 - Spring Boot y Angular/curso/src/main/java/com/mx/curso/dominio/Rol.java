package com.mx.curso.dominio;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity //Indica que la clase es una tabla
@Table(name="CURSO_ROLES") //especifica el nombre de la tabla
public class Rol {

    @Id //identifica la clave primaria
    @SequenceGenerator( //Define una secuencia de JPA que Hibernate usará para generar IDs automáticamente
        name = "seq_roles",  // Nombre que Hibernate le dará a este generador en el codigo
        sequenceName = "SEQ_roles", // Nombre de la secuencia
        allocationSize = 1 // Cuántos valores JPA, pide uno por uno
    )
    //Indica que la generación del ID será con una secuencia
    @GeneratedValue(strategy = GenerationType.SEQUENCE, //es para que use la secuencia de datos
        generator = "seq_roles") //Es el nombre que se definió en @SequenceGenerator

    private Integer idRol;
    private String privilegio;

    public Rol() {
    }

    public Rol(Integer idRol, String privilegio) {
        this.idRol = idRol;
        this.privilegio = privilegio;
    }

    public Integer getIdRol() {
        return idRol;
    }

    public void setIdRol(Integer idRol) {
        this.idRol = idRol;
    }

    public String getPrivilegio() {
        return privilegio;
    }

    public void setPrivilegio(String privilegio) {
        this.privilegio = privilegio;
    }

    @Override
    public String toString() {
        return "Rol [idRol=" + idRol + ", privilegio=" + privilegio + "]";
    }

    
    
}
