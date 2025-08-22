package com.tambo.tambo.vista;

import com.tambo.tambo.util.Parametros;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashMap;
import java.util.Map;

public class ConfiguracionFrame extends JFrame {
    private JTextField txtDiasAlerta;
    private JTextField txtPrecioMinimo;
    private JTextField txtDescuento5;
    private JTextField txtDescuento3;
    private JTextField txtDescuento1;

    public ConfiguracionFrame() {
        setTitle("Configuración de parámetros del sistema");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 5, 5));

        Parametros parametros = Parametros.getInstancia();

        add(new JLabel("Días para alerta:"));
        txtDiasAlerta = new JTextField(String.valueOf(parametros.getDiasAlerta()));
        add(txtDiasAlerta);

        add(new JLabel("Precio mínimo permitido:"));
        txtPrecioMinimo = new JTextField(String.valueOf(parametros.getPrecioMinimo()));
        add(txtPrecioMinimo);

        add(new JLabel("% Descuento (<=5 días):"));
        txtDescuento5 = new JTextField(String.valueOf((int)(parametros.getDescuentosPorDias().getOrDefault(5, 0.0)*100)));
        add(txtDescuento5);

        add(new JLabel("% Descuento (<=3 días):"));
        txtDescuento3 = new JTextField(String.valueOf((int)(parametros.getDescuentosPorDias().getOrDefault(3, 0.0)*100)));
        add(txtDescuento3);

        add(new JLabel("% Descuento (<=1 día):"));
        txtDescuento1 = new JTextField(String.valueOf((int)(parametros.getDescuentosPorDias().getOrDefault(1, 0.0)*100)));
        add(txtDescuento1);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener((ActionEvent e) -> guardarParametros());
        add(btnGuardar);
    }

    private void guardarParametros() {
        try {
            int diasAlerta = Integer.parseInt(txtDiasAlerta.getText());
            double precioMinimo = Double.parseDouble(txtPrecioMinimo.getText());
            double descuento5 = Double.parseDouble(txtDescuento5.getText()) / 100.0;
            double descuento3 = Double.parseDouble(txtDescuento3.getText()) / 100.0;
            double descuento1 = Double.parseDouble(txtDescuento1.getText()) / 100.0;
            Parametros parametros = Parametros.getInstancia();
            parametros.setDiasAlerta(diasAlerta);
            parametros.setPrecioMinimo(precioMinimo);
            Map<Integer, Double> descuentos = new HashMap<>();
            descuentos.put(5, descuento5);
            descuentos.put(3, descuento3);
            descuentos.put(1, descuento1);
            parametros.setDescuentosPorDias(descuentos);
            JOptionPane.showMessageDialog(this, "Parámetros guardados correctamente.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar parámetros: " + ex.getMessage());
        }
    }
} 