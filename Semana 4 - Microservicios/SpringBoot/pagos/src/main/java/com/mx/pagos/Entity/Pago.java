package com.mx.pagos.Entity;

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
@Table(name = "PAGOS")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@SQLDelete(sql = "UPDATE PAGOS SET DELETE_AT = CURRENT_TIMESTAMP WHERE ID_PAGO = ?")
@SQLRestriction("DELETE_AT")
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PAGO")
    private Integer idPago;
    @Column(name = "PEDIDO_ID", columnDefinition = "NUMBER")
    private Integer pedidoId;
    @Column(name = "METODO", columnDefinition = "NVARCHAR2(20) NOT NULL")
    private eMetodo metodo;
    @Column(name = "FECHA_PAGO", columnDefinition = "DATE")
    @CreationTimestamp
    private LocalDateTime fechaPago;
    @Column(name = "MONTO", columnDefinition = "NUMBER NOT NULL")
    private BigDecimal monto;
    @Column(name="ESTADO",columnDefinition = "NVARCHAR2(20) NOT NULL")
    @Enumerated(EnumType.STRING)
    private EEstado estado;
    @Column(name="DELETE_AT")
    private LocalDateTime deleteAt;

}
