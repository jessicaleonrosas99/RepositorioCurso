package com.mx.medicamento.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.mx.medicamento.Dominio.Medicamento;
import com.mx.medicamento.Repository.IMedicamentoRepository;

@Service
public class MedicamentoService implements IMedicamentoService{

    @Autowired //inyección de dependencias
    private IMedicamentoRepository repository; //repository accede a la bd sin escribir SQL manualmente

    //Metodos interface
    @Override
    public List<Medicamento> listar() {
        return repository.findAll();
    }

    @Override
    public void incrementarStock(Integer id, Integer cantidad) {
        repository.incrementarStock(id,cantidad);
    }

    @Override
    public void decrementarStock(Integer id, Integer cantidad) {
        repository.decrementarStock(id,cantidad);
    }

    @Override
    public void eliminar(Integer id) {
        repository.eliminarMedicamento(id);
    }

    @Override
    public void descuento(String laboratorio, Integer pDescuento) {
        repository.descuentoMedicamento(laboratorio, pDescuento);
    }

    

}

