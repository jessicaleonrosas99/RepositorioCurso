package com.mx.Computadora.Dominio;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity //esta anotacion indica que esta clase es una entidad de la base de datos
@Table(name = "COMPUTADORA") //nombre de la tabla en la base de datos
public class Computadora {

    @Id //anotacion que sirve para mapear el atributo java
    @GeneratedValue(strategy = GenerationType.IDENTITY) //indica que el id se generara solo
    private Integer idComputadora;
    @Column(columnDefinition = "MARCA")
    private String marca;
    @Column(columnDefinition = "RAM")
    private Integer ram;
    @Column(columnDefinition = "ALMACENAMIENTO")
    private Integer almacenamiento;
    @Column(columnDefinition = "PROCESADOR")
    private String procesador;
    @Column(columnDefinition = "TIPO")
    private Integer tipo;
    @Column(columnDefinition = "PRECIO")
    private Integer precio;
    @Column(columnDefinition = "FECHA_COMPRA", name = "FECHA_COMPRA")
    private LocalDate compra;

    public Computadora(){

    }

    public Computadora(Integer idComputadora, String marca, Integer ram, Integer almacenamiento, String procesador,
            Integer tipo, Integer precio, LocalDate compra) {
        this.idComputadora = idComputadora;
        this.marca = marca;
        this.ram = ram;
        this.almacenamiento = almacenamiento;
        this.procesador = procesador;
        this.tipo = tipo;
        this.precio = precio;
        this.compra = compra;
    }

    public Integer getIdComputadora() {
        return idComputadora;
    }

    public void setIdComputadora(Integer idComputadora) {
        this.idComputadora = idComputadora;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Integer getRam() {
        return ram;
    }

    public void setRam(Integer ram) {
        this.ram = ram;
    }

    public Integer getAlmacenamiento() {
        return almacenamiento;
    }

    public void setAlmacenamiento(Integer almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    public String getProcesador() {
        return procesador;
    }

    public void setProcesador(String procesador) {
        this.procesador = procesador;
    }

    public Integer getTipo() {
        return tipo;
    }

    public void setTipo(Integer tipo) {
        this.tipo = tipo;
    }

    public Integer getPrecio() {
        return precio;
    }

    public void setPrecio(Integer precio) {
        this.precio = precio;
    }

    public LocalDate getCompra() {
        return compra;
    }

    public void setCompra(LocalDate compra) {
        this.compra = compra;
    }

    @Override
    public String toString() {
        return "Computadora [idComputadora=" + idComputadora + ", marca=" + marca + ", ram=" + ram + ", almacenamiento="
                + almacenamiento + ", procesador=" + procesador + ", tipo=" + tipo + ", precio=" + precio + ", compra="
                + compra + "]";
    }

    

    


}
