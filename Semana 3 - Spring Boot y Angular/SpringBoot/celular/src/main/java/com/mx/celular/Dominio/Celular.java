package com.mx.celular.Dominio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table 
public class Celular {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_CEL")

    private Integer idCelular;
    private String marca;
    private String modelo;
    private Integer ram;
    private String procesador;
    private String almacenamiento;
    private Double precio;

    public Celular(){

    }

    public Celular(Integer idCelular, String marca, String modelo, Integer ram, String procesador,
            String almacenamiento, Double precio) {
        this.idCelular = idCelular;
        this.marca = marca;
        this.modelo = modelo;
        this.ram = ram;
        this.procesador = procesador;
        this.almacenamiento = almacenamiento;
        this.precio = precio;
    }

    public Integer getIdCelular() {
        return idCelular;
    }

    public void setIdCelular(Integer idCelular) {
        this.idCelular = idCelular;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Integer getRam() {
        return ram;
    }

    public void setRam(Integer ram) {
        this.ram = ram;
    }

    public String getProcesador() {
        return procesador;
    }

    public void setProcesador(String procesador) {
        this.procesador = procesador;
    }

    public String getAlmacenamiento() {
        return almacenamiento;
    }

    public void setAlmacenamiento(String almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Celular [idCelular=" + idCelular + ", marca=" + marca + ", modelo=" + modelo + ", ram=" + ram
                + ", procesador=" + procesador + ", almacenamiento=" + almacenamiento + ", precio=" + precio + "]";
    }

    
}
