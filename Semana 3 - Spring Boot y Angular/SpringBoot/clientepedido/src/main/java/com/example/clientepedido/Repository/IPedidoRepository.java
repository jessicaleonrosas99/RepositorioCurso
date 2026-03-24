package com.example.clientepedido.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.clientepedido.Dominio.Pedido;

import java.util.List;


public interface IPedidoRepository extends JpaRepository<Pedido, Integer>{
    //Jpa Repository me permite hacer consultas personalizadas en sql usando @Query

    @Query("SELECT p FROM Pedido p WHERE p.monto = :monto")
    List<Pedido> findByMonto(Integer monto);
    //@Param Conecta el parámetro del método con la consulta

    
}
