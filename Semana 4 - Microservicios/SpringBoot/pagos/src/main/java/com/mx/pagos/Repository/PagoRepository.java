package com.mx.pagos.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.pagos.Entity.Pago;

public interface PagoRepository extends JpaRepository<Pago,Integer>{
    public List<Pago> findByPedidoId(Integer pedidoId);

}
