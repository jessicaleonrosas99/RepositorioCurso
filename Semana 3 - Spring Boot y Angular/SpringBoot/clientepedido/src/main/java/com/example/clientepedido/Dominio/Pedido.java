package com.example.clientepedido.Dominio;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Pedido {

    @Id
    private Integer idPedido;
    private LocalDate fecha;
    private Integer monto;
    @ManyToOne(fetch = FetchType.EAGER) //muchos registros de esta entidad pertenecen a uno solo de otra entidad, fetchtype //va a traer al objeto y al que esta relacionado
    //@JsonIgnoreProperties("list") //evita ciclos infinitos entre Cliente y Pedido.
    @JoinColumn(name = "CLIENTE_ID") //Indica qué columna de la base de datos se usa para hacer la relación.
    private Cliente clienteId;

    public Pedido(){

    }

    public Pedido(Integer idPedido, LocalDate fecha, Integer monto, Cliente clienteId) {
        this.idPedido = idPedido;
        this.fecha = fecha;
        this.monto = monto;
        this.clienteId = clienteId;
    }

    public Integer getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Integer idPedido) {
        this.idPedido = idPedido;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Integer getMonto() {
        return monto;
    }

    public void setMonto(Integer monto) {
        this.monto = monto;
    }

    public Cliente getClienteId() {
        return clienteId;
    }

    public void setClienteId(Cliente clienteId) {
        this.clienteId = clienteId;
    }

    @Override
    public String toString() {
        return "Pedido [idPedido=" + idPedido + ", fecha=" + fecha + ", monto=" + monto + ", clienteId=" + clienteId
                + "]";
    }

    
}
