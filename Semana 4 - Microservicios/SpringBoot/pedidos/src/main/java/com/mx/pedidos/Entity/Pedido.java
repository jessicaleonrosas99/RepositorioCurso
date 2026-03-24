package com.mx.pedidos.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "PEDIDOS")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@SQLDelete(sql = "UPDATE PEDIDOS SET DELETE_AT = SYSDATE WHERE ID_PEDIDO")
@SQLRestriction("DELETE_AT IS NULL")
public class Pedido {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPedido;
    @Column(name = "CLIENTE_ID", columnDefinition = "NUMBER NOT NULL")
    private Integer clienteId;
    @CreationTimestamp
    @Column(name = "FECHA_PEDIDO", columnDefinition = "NVARCHAR (100) NOT NULL")
    private LocalDateTime fecha_pedido;
    @Column(name = "TOTAL", columnDefinition = "NUMBER")
    private BigDecimal total;
    @Column(name = "ESTADO", columnDefinition = "NVARCHAR (100) NOT NULL")
    @Enumerated(EnumType.STRING)
    private estadoEnum estado;
    @Column(name= "DELETE_AT")
    private LocalDateTime deleteAt;
    @Column(name= "PRODUCTO_ID")
    private Integer productoId;
}
