package com.mx.medicamento.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;

import com.mx.medicamento.Dominio.Medicamento;

public interface IMedicamentoRepository extends JpaRepository<Medicamento, Integer>{
    
    public List<Medicamento> findByLaboratorio(String laboratorio);

    //Procedimientos
    // @Param("P_ID_MEDICAMENTO") nombre del parámetro definido en Oracle para el ID
    // @Param("P_INCREMENTAR") nombre del parámetro definido en Oracle para la cantidad a sumar
    @Procedure(procedureName = "INCREMENTAR_STOCK")
    void incrementarStock(
        @Param("P_ID_MEDICAMENTO") Integer idMedicamento,
        @Param("P_INCREMENTAR") Integer incrementar
    );

    @Procedure(procedureName = "DECREMENTAR_STOCK")
    void decrementarStock(
        @Param("P_ID_MEDICAMENTO") Integer idMedicamento,
        @Param("P_DECREMENTAR") Integer decrementar // Resta la cantidad indicada al stock del medicamento
    );

    @Procedure(procedureName = "ELIMINAR_MEDICAMENTO")
    void eliminarMedicamento(
        @Param("P_ID_MEDICAMENTO") Integer idMedicamento //// Llama al procedimiento ELIMINAR_MEDICAMENTO en Oracle, solo recibe id
    );

    @Procedure(procedureName = "DESCUENTO_MEDICAMENTO") //Recibe el nombre del laboratorio y el porcentaje de descuento a aplicar
    void descuentoMedicamento(
        @Param("P_LABORATORIO") String laboratorio,
        @Param("P_DESCUENTO") Integer descuento
    );
}
