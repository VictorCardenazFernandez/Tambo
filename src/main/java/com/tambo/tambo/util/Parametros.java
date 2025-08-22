package com.tambo.tambo.util;

import java.util.HashMap;
import java.util.Map;

public class Parametros {
    private static Parametros instancia;
    private int diasAlerta;
    private double precioMinimo;
    private Map<Integer, Double> descuentosPorDias; // clave: días, valor: porcentaje

    private Parametros() {
        // Valores por defecto
        diasAlerta = 5;
        precioMinimo = 1.0;
        descuentosPorDias = new HashMap<>();
        descuentosPorDias.put(5, 0.10); // 10% si faltan 5 días
        descuentosPorDias.put(3, 0.20); // 20% si faltan 3 días
        descuentosPorDias.put(1, 0.30); // 30% si falta 1 día
    }

    public static Parametros getInstancia() {
        if (instancia == null) {
            instancia = new Parametros();
        }
        return instancia;
    }

    public int getDiasAlerta() { return diasAlerta; }
    public void setDiasAlerta(int diasAlerta) { this.diasAlerta = diasAlerta; }

    public double getPrecioMinimo() { return precioMinimo; }
    public void setPrecioMinimo(double precioMinimo) { this.precioMinimo = precioMinimo; }

    public Map<Integer, Double> getDescuentosPorDias() { return descuentosPorDias; }
    public void setDescuentosPorDias(Map<Integer, Double> descuentosPorDias) { this.descuentosPorDias = descuentosPorDias; }
} 