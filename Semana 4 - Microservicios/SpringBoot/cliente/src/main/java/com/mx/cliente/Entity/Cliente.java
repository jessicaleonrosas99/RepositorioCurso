package com.mx.cliente.Entity;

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
@Table(name = "CLIENTES")
@Getter //ES UNA ANOTACION DEL PROYECTO LOOMBOK QUE ME AYUDA A GENERAR LOS GETTER DE MI CLASE
@Setter //ES UNA ANOTACION DEL PROYECTO LOOMBOK QUE ME AYUDA A GENERAR LOS SETTER DE MI CLASE
@NoArgsConstructor //ES UNA ANOTACION DEL PROYECTO LOOMBOK QUE ME AYUDA A GENERAR EL CONSTRUCTOR VACIO DE MI CLASE
@AllArgsConstructor //ES UNA ANOTACION DEL PROYECTO LOOMBOK QUE ME AYUDA A GENERAR EL CONSTRUCTOR PARAMETRIZADO DE MI CLASE
@ToString //ES UNA ANOTACION DEL PROYECTO LOMBOK QUE ME AYUDA A GENERAR EL TOSTRING DE MI CLASE
@SQLDelete(sql = "UPDATE CLIENTES SET DELETE_AT = SYSDATE WHERE ID_CLIENTE = ?")
//SOBREESCRIBE EL COMANDO DELETE DE SQL PQARA QUE EN SU LUGAR HAGA UN UPDATE Y MARQUE LA FECHA DE BORRADO
@SQLRestriction("DELETE_AT IS NULL")
//FILTRA AUTOMATICAMENTE TODAS LAS CONSULTAS (SELECT) PARA QUE SOLO TRAIGA REGISTROS QUE NO HAYAN SIDO BORRADOS


public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_CLIENTE", columnDefinition = "NUMBER")
    private Integer idCliente;

    @Column(name = "NOMBRE", columnDefinition = "NVARCHAR2(100) NOT NULL")
    private String nombre;

    @Column(name = "APELLIDO", columnDefinition = "NVARCHAR2(100) NOT NULL")
    private String apellido;

    @Column(name = "EMAIL", columnDefinition = "NVARCHAR2(100) NOT NULL")
    private String email;

    @Column(name = "TELEFONO", columnDefinition = "NVARCHAR2(100) NOT NULL")
    private String telefono;

    @Column(name = "CALLE", columnDefinition = "NVARCHAR2(100) NOT NULL")
    private String calle;

    @Column(name = "COLONIA", columnDefinition = "NVARCHAR2(100) NOT NULL")
    private String colonia;

    @Column(name = "NUMERO", columnDefinition = "NVARCHAR2(100) NOT NULL")
    private String numero;

    @Column(name = "DELETE_AT")
    private LocalDateTime deleteAt;
    
}
