package com.tambo.tambo.modelo;

import java.time.LocalDate;

public class Producto {
    private int idProducto;
    private String nombre;
    private LocalDate fechaVencimiento;
    private double precio;
    private double precioConDescuento;
    private LocalDate fechaActualizacion;
    private int cantidad;
    private String descripcion;
    private String marca;
    private int idDescuento;

    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(LocalDate fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public double getPrecioConDescuento() { return precioConDescuento; }
    public void setPrecioConDescuento(double precioConDescuento) { this.precioConDescuento = precioConDescuento; }
    public LocalDate getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDate fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public int getIdDescuento() { return idDescuento; }
    public void setIdDescuento(int idDescuento) { this.idDescuento = idDescuento; }

    public Producto() {}
    public Producto(int idProducto, String nombre, LocalDate fechaVencimiento, double precio, double precioConDescuento, LocalDate fechaActualizacion, int cantidad, String descripcion, String marca, int idDescuento) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.fechaVencimiento = fechaVencimiento;
        this.precio = precio;
        this.precioConDescuento = precioConDescuento;
        this.fechaActualizacion = fechaActualizacion;
        this.cantidad = cantidad;
        this.descripcion = descripcion;
        this.marca = marca;
        this.idDescuento = idDescuento;
    }
    @Override
    public String toString() {
        return "Producto{" +
                "idProducto=" + idProducto +
                ", nombre='" + nombre + '\'' +
                ", fechaVencimiento=" + fechaVencimiento +
                ", precio=" + precio +
                ", precioConDescuento=" + precioConDescuento +
                ", fechaActualizacion=" + fechaActualizacion +
                ", cantidad=" + cantidad +
                ", descripcion='" + descripcion + '\'' +
                ", marca='" + marca + '\'' +
                ", idDescuento=" + idDescuento +
                '}';
    }
} 