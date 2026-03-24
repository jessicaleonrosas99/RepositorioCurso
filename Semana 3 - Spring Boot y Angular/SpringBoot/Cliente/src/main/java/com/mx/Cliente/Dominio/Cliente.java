package com.mx.Cliente.Dominio;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity //esta anotacion indica que esta clase es una entidad de la base de datos
@Table(name = "CLIENTE1") //esta anotacion indica el nombre de la tabla a la que me estoy refiriendo en la base de datos
//con la conexion ya establecida mapeara la tabla coincidente con el nombre, en dado caso que con el nombre de la clase
//coincida con el nombre de la tabla en la base de taos, no es necesario colocar el nombre despues de @Table
public class Cliente {

    @Id 
    //anotacion que sirve para mapear el atributo java con el campo que representa la primary key e indicar a jpa
    //este atributo java es la llave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) //indica que el id se generara solo
    private Integer idCliente;
    @Column(columnDefinition = "NOMBRE") //indica el nombre de la columna a la que se refiere mi atributo java
    private String nombre;
    @Column(columnDefinition = "APELLIDO")
    private String apellido;
    @Column(columnDefinition = "EMAIL")
    private String email;
    @Column(columnDefinition = "TELEFONO")
    private String telefono;
    @Column(columnDefinition = "CIUDAD")
    private String ciudad;
    @Column(columnDefinition = "FECHA_REGISTRO", name = "FECHA_REGISTRO")
    private LocalDate registro;

    public Cliente(){

    }

    public Cliente(Integer idCliente, String nombre, String apellido, String email, String telefono, String ciudad,
            LocalDate registro) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.ciudad = ciudad;
        this.registro = registro;
    }

    public Integer getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public LocalDate getRegistro() {
        return registro;
    }

    public void setRegistro(LocalDate registro) {
        this.registro = registro;
    }

    @Override
    public String toString() {
        return "Cliente [idCliente=" + idCliente + ", nombre=" + nombre + ", apellido=" + apellido + ", email=" + email
                + ", telefono=" + telefono + ", ciudad=" + ciudad + ", registro=" + registro + "]";
    }
    
    

}
