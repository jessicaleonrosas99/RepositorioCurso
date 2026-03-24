package com.mx.producto.Entity;



import java.time.LocalDateTime;

import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name="PRODUCTOS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@SQLDelete(sql = "UPDATE PRODUCTOS SET DELETE_AT = SYSDATE WHERE ID_PRODUCTO = ?")
@SQLRestriction("DELETE_AT IS NULL")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PRODUCTO", columnDefinition = "NUMBER")
    private Integer idProducto;

    @Column(name = "NOMBRE", columnDefinition = "NVARCHAR2(100) NOT NULL")
    private String nombre;

    @Column(name= "DESCRIPCION", columnDefinition = "NVARCHAR2(100) NOT NULL")
    private String descripcion;

    @Column(name = "PRECIO",columnDefinition = "NVARCHAR2(100) NOT NULL")
    private Integer precio;

    @Column(name = "STOCK", columnDefinition = "NVARCHAR2(100) NOT NULL")
    private Integer stock;

    @Column(name = "CATEGORIA", columnDefinition = "NVARCHAR2(100) NOT NULL")
    private String categoria;

    @Column(name= "DELETE_AT")
    private LocalDateTime deleteAt;
    
}
