package com.cibertec.sistematutorias.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tutor")
public class Tutor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_tutor;

    private String nombres;
    private String apellidos;
    private String especialidad;
    private String nivel;
    private String grado_asignado;
    private String seccion_asignada;
    private String correo;
    private String estado;

    public Tutor() {
    }

    public Integer getId_tutor() {
        return id_tutor;
    }

    public void setId_tutor(Integer id_tutor) {
        this.id_tutor = id_tutor;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getGrado_asignado() {
        return grado_asignado;
    }

    public void setGrado_asignado(String grado_asignado) {
        this.grado_asignado = grado_asignado;
    }

    public String getSeccion_asignada() {
        return seccion_asignada;
    }

    public void setSeccion_asignada(String seccion_asignada) {
        this.seccion_asignada = seccion_asignada;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}