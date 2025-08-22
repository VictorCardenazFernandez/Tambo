package com.tambo.tambo.vista;

import com.tambo.tambo.util.Parametros;
import com.tambo.tambo.util.ColorPalette;
import javax.swing.*;
import java.awt.*;

public class ConfiguracionPanel extends JPanel {
    private JTextField txtDiasAlerta;
    private JTextField txtPrecioMinimo;
    private JTextField txtPorcentajeDescuento;
    private Parametros parametros;

    public ConfiguracionPanel() {
        this.parametros = Parametros.getInstancia();
        initializePanel();
        cargarParametros();
    }

    private void initializePanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(ColorPalette.CREAM_WHITE);

        JLabel tituloLabel = new JLabel("Configuración de Parámetros");
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 24));
        tituloLabel.setForeground(ColorPalette.PRIMARY_PURPLE);
        tituloLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(ColorPalette.CREAM_WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblDias = new JLabel("Días de Alerta:");
        lblDias.setForeground(ColorPalette.PRIMARY_PURPLE);
        lblDias.setFont(new Font("Arial", Font.BOLD, 14));
        formPanel.add(lblDias, gbc);
        
        gbc.gridx = 1;
        txtDiasAlerta = new JTextField(20);
        txtDiasAlerta.setFont(new Font("Arial", Font.PLAIN, 14));
        txtDiasAlerta.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ColorPalette.PRIMARY_PURPLE, 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        formPanel.add(txtDiasAlerta, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        JLabel lblPrecio = new JLabel("Precio Mínimo:");
        lblPrecio.setForeground(ColorPalette.PRIMARY_PURPLE);
        lblPrecio.setFont(new Font("Arial", Font.BOLD, 14));
        formPanel.add(lblPrecio, gbc);
        
        gbc.gridx = 1;
        txtPrecioMinimo = new JTextField(20);
        txtPrecioMinimo.setFont(new Font("Arial", Font.PLAIN, 14));
        txtPrecioMinimo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ColorPalette.PRIMARY_PURPLE, 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        formPanel.add(txtPrecioMinimo, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        JLabel lblDescuento = new JLabel("Descuentos por Días:");
        lblDescuento.setForeground(ColorPalette.PRIMARY_PURPLE);
        lblDescuento.setFont(new Font("Arial", Font.BOLD, 14));
        formPanel.add(lblDescuento, gbc);
        
        gbc.gridx = 1;
        txtPorcentajeDescuento = new JTextField(20);
        txtPorcentajeDescuento.setFont(new Font("Arial", Font.PLAIN, 14));
        txtPorcentajeDescuento.setText("5:10%, 3:20%, 1:30%");
        txtPorcentajeDescuento.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ColorPalette.PRIMARY_PURPLE, 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        formPanel.add(txtPorcentajeDescuento, gbc);

        JButton btnGuardar = new JButton("Guardar Configuración");
        btnGuardar.setBackground(ColorPalette.ACCENT_GOLD);
        btnGuardar.setForeground(ColorPalette.DARK_GRAY);
        btnGuardar.setFont(new Font("Arial", Font.BOLD, 14));
        btnGuardar.setFocusPainted(false);
        btnGuardar.setBorder(BorderFactory.createEmptyBorder(12, 24, 12, 24));
        btnGuardar.addActionListener(e -> guardarConfiguracion());

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(btnGuardar, gbc);

        add(tituloLabel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
    }

    private void cargarParametros() {
        txtDiasAlerta.setText(String.valueOf(parametros.getDiasAlerta()));
        txtPrecioMinimo.setText(String.valueOf(parametros.getPrecioMinimo()));
        txtPorcentajeDescuento.setText("5:10%, 3:20%, 1:30%");
    }

    private void guardarConfiguracion() {
        try {
            int diasAlerta = Integer.parseInt(txtDiasAlerta.getText());
            double precioMinimo = Double.parseDouble(txtPrecioMinimo.getText());

            parametros.setDiasAlerta(diasAlerta);
            parametros.setPrecioMinimo(precioMinimo);

            JOptionPane.showMessageDialog(this, 
                "Configuración guardada exitosamente", 
                "Éxito", 
                JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, ingrese valores numéricos válidos", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
} 