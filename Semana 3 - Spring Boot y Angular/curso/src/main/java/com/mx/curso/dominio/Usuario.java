package com.mx.curso.dominio;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name="CURSO_USUARIOS")
public class Usuario {

@Id
private Integer idUsuario;
private String nombre;
private String app;
private String apm;
private String sexo;
private String correo;
private Date fechaNacimiento;
private Date fechaCreacion;

@ManyToOne //Muchos usuarios pueden tener un mismo rol
@JoinColumn(name="ROL_ID")  //El rol se guarda usando la clave foránea ROL_ID
private Rol rol;

public Usuario() {
}

public Usuario(Integer idUsuario, String nombre, String app, String apm, String sexo, String correo,
        Date fechaNacimiento, Date fechaCreacion, Rol rol) {
    this.idUsuario = idUsuario;
    this.nombre = nombre;
    this.app = app;
    this.apm = apm;
    this.sexo = sexo;
    this.correo = correo;
    this.fechaNacimiento = fechaNacimiento;
    this.fechaCreacion = fechaCreacion;
    this.rol = rol;
}

public Integer getIdUsuario() {
    return idUsuario;
}

public void setIdUsuario(Integer idUsuario) {
    this.idUsuario = idUsuario;
}

public String getNombre() {
    return nombre;
}

public void setNombre(String nombre) {
    this.nombre = nombre;
}

public String getApp() {
    return app;
}

public void setApp(String app) {
    this.app = app;
}

public String getApm() {
    return apm;
}

public void setApm(String apm) {
    this.apm = apm;
}

public String getSexo() {
    return sexo;
}

public void setSexo(String sexo) {
    this.sexo = sexo;
}

public String getCorreo() {
    return correo;
}

public void setCorreo(String correo) {
    this.correo = correo;
}

public Date getFechaNacimiento() {
    return fechaNacimiento;
}

public void setFechaNacimiento(Date fechaNacimiento) {
    this.fechaNacimiento = fechaNacimiento;
}

public Date getFechaCreacion() {
    return fechaCreacion;
}

public void setFechaCreacion(Date fechaCreacion) {
    this.fechaCreacion = fechaCreacion;
}

public Rol getRol() {
    return rol;
}

public void setRol(Rol rol) {
    this.rol = rol;
}

@Override
public String toString() {
    return "Usuario [idUsuario=" + idUsuario + ", nombre=" + nombre + ", app=" + app + ", apm=" + apm + ", sexo=" + sexo
            + ", correo=" + correo + ", fechaNacimiento=" + fechaNacimiento + ", fechaCreacion=" + fechaCreacion
            + ", rol=" + rol + "]";
}


}
