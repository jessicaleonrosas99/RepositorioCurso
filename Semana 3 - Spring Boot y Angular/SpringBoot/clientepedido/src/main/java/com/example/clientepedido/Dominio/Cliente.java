package com.example.clientepedido.Dominio;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity //esta clase es una entidad de la base de datos
@Table //se refiere a la tabla en bd, si la tabla coincide con el nombre ya no es necesario colocar el nombre despues de table
public class Cliente {

    @Id
    private Integer idCliente;
    private String nombre;
    private String ciudad;
    @OneToMany(mappedBy = "clienteId", cascade = CascadeType.ALL)
    //@JsonManagedReference //lado padre (Cliente)
    private List<Pedido> list = new ArrayList<>(); //de preferencia se hace primero la clase hija para evitar problemas

    public Cliente(){

    }

    public Cliente(Integer idCliente, String nombre, String ciudad) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.ciudad = ciudad;
  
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

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    @Override
    public String toString() {
        return "Cliente [idCliente=" + idCliente + ", nombre=" + nombre + ", ciudad=" + ciudad + "]";
    }

    
    
}
