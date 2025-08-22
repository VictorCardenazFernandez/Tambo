package com.tambo.tambo.modelo;

import java.time.LocalDateTime;

public class Historial {
    private int idHistorial;
    private String tipo;
    private LocalDateTime fecha;
    private String descripcion;
    private int idUsuario;

    public int getIdHistorial() { return idHistorial; }
    public void setIdHistorial(int idHistorial) { this.idHistorial = idHistorial; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public Historial() {}
    public Historial(int idHistorial, String tipo, LocalDateTime fecha, String descripcion, int idUsuario) {
        this.idHistorial = idHistorial;
        this.tipo = tipo;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.idUsuario = idUsuario;
    }
    @Override
    public String toString() {
        return "Historial{" +
                "idHistorial=" + idHistorial +
                ", tipo='" + tipo + '\'' +
                ", fecha=" + fecha +
                ", descripcion='" + descripcion + '\'' +
                ", idUsuario=" + idUsuario +
                '}';
    }
} 