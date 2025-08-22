package com.tambo.tambo.modelo;

import java.time.LocalDateTime;

public class Alerta {
    private int idAlerta;
    private LocalDateTime fecha;
    private String mensaje;
    private boolean leida;
    private int idProducto;
    private int idUsuario;

    public int getIdAlerta() { return idAlerta; }
    public void setIdAlerta(int idAlerta) { this.idAlerta = idAlerta; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    public boolean isLeida() { return leida; }
    public void setLeida(boolean leida) { this.leida = leida; }
    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public Alerta() {}
    public Alerta(int idAlerta, LocalDateTime fecha, String mensaje, boolean leida, int idProducto, int idUsuario) {
        this.idAlerta = idAlerta;
        this.fecha = fecha;
        this.mensaje = mensaje;
        this.leida = leida;
        this.idProducto = idProducto;
        this.idUsuario = idUsuario;
    }
    @Override
    public String toString() {
        return "Alerta{" +
                "idAlerta=" + idAlerta +
                ", fecha=" + fecha +
                ", mensaje='" + mensaje + '\'' +
                ", leida=" + leida +
                ", idProducto=" + idProducto +
                ", idUsuario=" + idUsuario +
                '}';
    }
} 