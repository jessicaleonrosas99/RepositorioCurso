package com.mx.medicamento.Service;

import java.util.List;

import com.mx.medicamento.Dominio.Medicamento;

public interface IMedicamentoService{

    List<Medicamento> listar();

    void incrementarStock(Integer id, Integer cantidad);

    void decrementarStock(Integer id, Integer cantidad);

    void eliminar(Integer id);

    void descuento(String laboratorio, Integer pDescuento);
}
