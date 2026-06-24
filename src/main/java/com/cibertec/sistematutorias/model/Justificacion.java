package com.cibertec.sistematutorias.model;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "justificacion")
public class Justificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_justificacion;

    private LocalDate fecha_falta;
    private LocalDate fecha_solicitud;
    private String motivo;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    private String estado_justificacion;

    @Column(columnDefinition = "TEXT")
    private String respuesta;

    private String estado;

    @ManyToOne
    @JoinColumn(name = "id_estudiante")
    private Estudiante estudiante;

    @ManyToOne
    @JoinColumn(name = "id_usuario_solicitante")
    private Usuario solicitante;

    @ManyToOne
    @JoinColumn(name = "id_usuario_revisor")
    private Usuario revisor;

    public Justificacion() {
    }

    public Integer getId_justificacion() {
        return id_justificacion;
    }

    public void setId_justificacion(Integer id_justificacion) {
        this.id_justificacion = id_justificacion;
    }

    public LocalDate getFecha_falta() {
        return fecha_falta;
    }

    public void setFecha_falta(LocalDate fecha_falta) {
        this.fecha_falta = fecha_falta;
    }

    public LocalDate getFecha_solicitud() {
        return fecha_solicitud;
    }

    public void setFecha_solicitud(LocalDate fecha_solicitud) {
        this.fecha_solicitud = fecha_solicitud;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado_justificacion() {
        return estado_justificacion;
    }

    public void setEstado_justificacion(String estado_justificacion) {
        this.estado_justificacion = estado_justificacion;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public Usuario getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(Usuario solicitante) {
        this.solicitante = solicitante;
    }

    public Usuario getRevisor() {
        return revisor;
    }

    public void setRevisor(Usuario revisor) {
        this.revisor = revisor;
    }
}