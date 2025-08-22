package com.tambo.tambo.vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import com.tambo.tambo.util.ColorPalette;

public class DescuentosPanel extends JPanel {
    private JTable tablaDescuentos;
    private DefaultTableModel modeloTabla;
    
    public DescuentosPanel() {
        initializePanel();
        cargarDescuentosSimulados();
    }

    private void initializePanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(ColorPalette.CREAM_WHITE);

        JLabel tituloLabel = new JLabel("Productos en Descuento");
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 24));
        tituloLabel.setForeground(ColorPalette.PRIMARY_PURPLE);
        tituloLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        String[] columnas = {"ID", "Producto", "Precio Original", "Precio Descuento", "% Descuento", "Días Restantes", "Stock"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaDescuentos = new JTable(modeloTabla);
        tablaDescuentos.setRowHeight(30);
        tablaDescuentos.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tablaDescuentos.getTableHeader().setBackground(ColorPalette.PRIMARY_PURPLE);
        tablaDescuentos.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(tablaDescuentos);
        scrollPane.setBorder(BorderFactory.createLineBorder(ColorPalette.PRIMARY_PURPLE, 1));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBackground(ColorPalette.CREAM_WHITE);
        
        JButton btnAplicarDescuento = new JButton("Aplicar Descuento");
        btnAplicarDescuento.setBackground(ColorPalette.ACCENT_GOLD);
        btnAplicarDescuento.setForeground(ColorPalette.DARK_GRAY);
        btnAplicarDescuento.setFont(new Font("Arial", Font.BOLD, 12));
        btnAplicarDescuento.setFocusPainted(false);
        btnAplicarDescuento.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        
        JButton btnRemoverDescuento = new JButton("Remover Descuento");
        btnRemoverDescuento.setBackground(ColorPalette.WARNING_ORANGE);
        btnRemoverDescuento.setForeground(Color.WHITE);
        btnRemoverDescuento.setFont(new Font("Arial", Font.BOLD, 12));
        btnRemoverDescuento.setFocusPainted(false);
        btnRemoverDescuento.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        
        JButton btnConfigurar = new JButton("Configurar Descuentos");
        btnConfigurar.setBackground(ColorPalette.LIGHT_PURPLE);
        btnConfigurar.setForeground(Color.WHITE);
        btnConfigurar.setFont(new Font("Arial", Font.BOLD, 12));
        btnConfigurar.setFocusPainted(false);
        btnConfigurar.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        
        buttonPanel.add(btnAplicarDescuento);
        buttonPanel.add(btnRemoverDescuento);
        buttonPanel.add(btnConfigurar);

        add(tituloLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void cargarDescuentosSimulados() {
        modeloTabla.setRowCount(0);
        
        Object[][] datos = {
            {1, "Yogurt Natural 500g", 2.80, 2.24, "20%", 1, 15},
            {2, "Leche Entera 1L", 3.50, 3.15, "10%", 2, 25},
            {3, "Queso Fresco 250g", 4.20, 3.78, "10%", 5, 30},
            {4, "Crema de Leche 250ml", 3.20, 2.56, "20%", 3, 18},
            {5, "Yogurt de Fresa 400g", 3.10, 2.48, "20%", 4, 22},
            {6, "Queso Mozzarella 300g", 6.50, 5.85, "10%", 6, 8},
            {7, "Leche Condensada 395g", 4.80, 3.84, "20%", 7, 40},
            {8, "Mantequilla 200g", 5.50, 4.40, "20%", 8, 20},
            {9, "Queso Edam 500g", 8.90, 7.12, "20%", 10, 12},
            {10, "Leche Deslactosada 1L", 4.00, 3.20, "20%", 12, 15}
        };
        
        for (Object[] fila : datos) {
            modeloTabla.addRow(fila);
        }
    }
} 