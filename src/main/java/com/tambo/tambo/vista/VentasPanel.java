package com.tambo.tambo.vista;

import javax.swing.*;
import java.awt.*;
import com.tambo.tambo.util.ColorPalette;

public class VentasPanel extends JPanel {
    private JTextField txtCliente;
    private JTextField txtProducto;
    private JTextField txtCantidad;
    private JTextField txtPrecio;
    private JTextArea txtObservaciones;
    private JLabel lblTotal;
    
    public VentasPanel() {
        initializePanel();
    }

    private void initializePanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(ColorPalette.CREAM_WHITE);

        JLabel tituloLabel = new JLabel("Registro de Venta");
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 24));
        tituloLabel.setForeground(ColorPalette.PRIMARY_PURPLE);
        tituloLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(ColorPalette.CREAM_WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblCliente = new JLabel("Cliente:");
        lblCliente.setForeground(ColorPalette.PRIMARY_PURPLE);
        lblCliente.setFont(new Font("Arial", Font.BOLD, 14));
        formPanel.add(lblCliente, gbc);
        
        gbc.gridx = 1;
        txtCliente = new JTextField(20);
        txtCliente.setFont(new Font("Arial", Font.PLAIN, 14));
        txtCliente.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ColorPalette.PRIMARY_PURPLE, 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        formPanel.add(txtCliente, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        JLabel lblProducto = new JLabel("Producto:");
        lblProducto.setForeground(ColorPalette.PRIMARY_PURPLE);
        lblProducto.setFont(new Font("Arial", Font.BOLD, 14));
        formPanel.add(lblProducto, gbc);
        
        gbc.gridx = 1;
        txtProducto = new JTextField(20);
        txtProducto.setFont(new Font("Arial", Font.PLAIN, 14));
        txtProducto.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ColorPalette.PRIMARY_PURPLE, 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        formPanel.add(txtProducto, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        JLabel lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setForeground(ColorPalette.PRIMARY_PURPLE);
        lblCantidad.setFont(new Font("Arial", Font.BOLD, 14));
        formPanel.add(lblCantidad, gbc);
        
        gbc.gridx = 1;
        txtCantidad = new JTextField(20);
        txtCantidad.setFont(new Font("Arial", Font.PLAIN, 14));
        txtCantidad.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ColorPalette.PRIMARY_PURPLE, 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        formPanel.add(txtCantidad, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        JLabel lblPrecio = new JLabel("Precio Unitario:");
        lblPrecio.setForeground(ColorPalette.PRIMARY_PURPLE);
        lblPrecio.setFont(new Font("Arial", Font.BOLD, 14));
        formPanel.add(lblPrecio, gbc);
        
        gbc.gridx = 1;
        txtPrecio = new JTextField(20);
        txtPrecio.setFont(new Font("Arial", Font.PLAIN, 14));
        txtPrecio.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ColorPalette.PRIMARY_PURPLE, 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        formPanel.add(txtPrecio, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        JLabel lblObservaciones = new JLabel("Observaciones:");
        lblObservaciones.setForeground(ColorPalette.PRIMARY_PURPLE);
        lblObservaciones.setFont(new Font("Arial", Font.BOLD, 14));
        formPanel.add(lblObservaciones, gbc);
        
        gbc.gridx = 1;
        txtObservaciones = new JTextArea(3, 20);
        txtObservaciones.setFont(new Font("Arial", Font.PLAIN, 14));
        txtObservaciones.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ColorPalette.PRIMARY_PURPLE, 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        JScrollPane scrollPane = new JScrollPane(txtObservaciones);
        formPanel.add(scrollPane, gbc);

        gbc.gridx = 0; gbc.gridy = 5;
        JLabel lblTotalLabel = new JLabel("Total:");
        lblTotalLabel.setForeground(ColorPalette.PRIMARY_PURPLE);
        lblTotalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        formPanel.add(lblTotalLabel, gbc);
        
        gbc.gridx = 1;
        lblTotal = new JLabel("S/ 0.00");
        lblTotal.setForeground(ColorPalette.PRIMARY_PURPLE);
        lblTotal.setFont(new Font("Arial", Font.BOLD, 18));
        formPanel.add(lblTotal, gbc);

        JButton btnCalcular = new JButton("Calcular Total");
        btnCalcular.setBackground(ColorPalette.ACCENT_GOLD);
        btnCalcular.setForeground(ColorPalette.DARK_GRAY);
        btnCalcular.setFont(new Font("Arial", Font.BOLD, 14));
        btnCalcular.setFocusPainted(false);
        btnCalcular.setBorder(BorderFactory.createEmptyBorder(12, 24, 12, 24));
        btnCalcular.addActionListener(e -> calcularTotal());

        JButton btnRegistrar = new JButton("Registrar Venta");
        btnRegistrar.setBackground(ColorPalette.SUCCESS_GREEN);
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFont(new Font("Arial", Font.BOLD, 14));
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.setBorder(BorderFactory.createEmptyBorder(12, 24, 12, 24));
        btnRegistrar.addActionListener(e -> registrarVenta());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(ColorPalette.CREAM_WHITE);
        buttonPanel.add(btnCalcular);
        buttonPanel.add(btnRegistrar);

        gbc.gridx = 0; gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonPanel, gbc);

        add(tituloLabel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
    }

    private void calcularTotal() {
        try {
            int cantidad = Integer.parseInt(txtCantidad.getText());
            double precio = Double.parseDouble(txtPrecio.getText());
            double total = cantidad * precio;
            lblTotal.setText(String.format("S/ %.2f", total));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, ingrese valores numéricos válidos", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void registrarVenta() {
        if (txtCliente.getText().trim().isEmpty() || txtProducto.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, complete todos los campos obligatorios", 
                "Campos Vacíos", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        JOptionPane.showMessageDialog(this, 
            "Venta registrada exitosamente", 
            "Éxito", 
            JOptionPane.INFORMATION_MESSAGE);
        
        limpiarFormulario();
    }

    private void limpiarFormulario() {
        txtCliente.setText("");
        txtProducto.setText("");
        txtCantidad.setText("");
        txtPrecio.setText("");
        txtObservaciones.setText("");
        lblTotal.setText("S/ 0.00");
    }
} 