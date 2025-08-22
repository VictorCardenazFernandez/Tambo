package com.tambo.tambo.modelo;

public class Descuento {
    private int idDescuento;
    private int rangoDias;
    private double porcentaje;
    private boolean activo;

    public int getIdDescuento() { return idDescuento; }
    public void setIdDescuento(int idDescuento) { this.idDescuento = idDescuento; }
    public int getRangoDias() { return rangoDias; }
    public void setRangoDias(int rangoDias) { this.rangoDias = rangoDias; }
    public double getPorcentaje() { return porcentaje; }
    public void setPorcentaje(double porcentaje) { this.porcentaje = porcentaje; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public Descuento() {}
    public Descuento(int idDescuento, int rangoDias, double porcentaje, boolean activo) {
        this.idDescuento = idDescuento;
        this.rangoDias = rangoDias;
        this.porcentaje = porcentaje;
        this.activo = activo;
    }
    @Override
    public String toString() {
        return "Descuento{" +
                "idDescuento=" + idDescuento +
                ", rangoDias=" + rangoDias +
                ", porcentaje=" + porcentaje +
                ", activo=" + activo +
                '}';
    }
} 