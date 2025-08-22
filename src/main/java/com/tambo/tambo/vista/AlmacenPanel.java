package com.tambo.tambo.vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import com.tambo.tambo.util.ColorPalette;

public class AlmacenPanel extends JPanel {
    private JTable tablaProductos;
    private DefaultTableModel modeloTabla;
    
    public AlmacenPanel() {
        initializePanel();
        cargarProductosSimulados();
    }

    private void initializePanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(ColorPalette.CREAM_WHITE);

        JLabel tituloLabel = new JLabel("Inventario de Almacén");
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 24));
        tituloLabel.setForeground(ColorPalette.PRIMARY_PURPLE);
        tituloLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        String[] columnas = {"ID", "Producto", "Categoría", "Stock", "Precio", "Proveedor", "Ubicación"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaProductos = new JTable(modeloTabla);
        tablaProductos.setRowHeight(30);
        tablaProductos.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tablaProductos.getTableHeader().setBackground(ColorPalette.PRIMARY_PURPLE);
        tablaProductos.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(tablaProductos);
        scrollPane.setBorder(BorderFactory.createLineBorder(ColorPalette.PRIMARY_PURPLE, 1));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBackground(ColorPalette.CREAM_WHITE);
        
        JButton btnAgregar = new JButton("Agregar Producto");
        btnAgregar.setBackground(ColorPalette.ACCENT_GOLD);
        btnAgregar.setForeground(ColorPalette.DARK_GRAY);
        btnAgregar.setFont(new Font("Arial", Font.BOLD, 12));
        btnAgregar.setFocusPainted(false);
        btnAgregar.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        
        JButton btnEditar = new JButton("Editar");
        btnEditar.setBackground(ColorPalette.LIGHT_PURPLE);
        btnEditar.setForeground(Color.WHITE);
        btnEditar.setFont(new Font("Arial", Font.BOLD, 12));
        btnEditar.setFocusPainted(false);
        btnEditar.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        
        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBackground(ColorPalette.WARNING_ORANGE);
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFont(new Font("Arial", Font.BOLD, 12));
        btnEliminar.setFocusPainted(false);
        btnEliminar.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        
        buttonPanel.add(btnAgregar);
        buttonPanel.add(btnEditar);
        buttonPanel.add(btnEliminar);

        add(tituloLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void cargarProductosSimulados() {
        modeloTabla.setRowCount(0);
        
        Object[][] datos = {
            {1, "Leche Entera 1L", "Lácteos", 150, 3.50, "Gloria S.A.", "Estante A1"},
            {2, "Yogurt Natural 500g", "Lácteos", 80, 2.80, "Laive S.A.", "Estante A2"},
            {3, "Queso Fresco 250g", "Lácteos", 120, 4.20, "Pura Vida", "Estante A3"},
            {4, "Mantequilla 200g", "Lácteos", 95, 5.50, "Gloria S.A.", "Estante A4"},
            {5, "Crema de Leche 250ml", "Lácteos", 60, 3.20, "Laive S.A.", "Estante A5"},
            {6, "Leche Condensada 395g", "Lácteos", 200, 4.80, "Gloria S.A.", "Estante B1"},
            {7, "Queso Edam 500g", "Lácteos", 45, 8.90, "Pura Vida", "Estante B2"},
            {8, "Yogurt de Fresa 400g", "Lácteos", 75, 3.10, "Laive S.A.", "Estante B3"},
            {9, "Leche Deslactosada 1L", "Lácteos", 40, 4.00, "Gloria S.A.", "Estante B4"},
            {10, "Queso Mozzarella 300g", "Lácteos", 30, 6.50, "Pura Vida", "Estante B5"},
            {11, "Pan Integral 500g", "Panadería", 100, 2.50, "Panadería Central", "Estante C1"},
            {12, "Galletas de Vainilla 200g", "Panadería", 85, 1.80, "Dulces del Valle", "Estante C2"},
            {13, "Aceite de Oliva 500ml", "Aceites", 70, 12.50, "Aceites Premium", "Estante D1"},
            {14, "Arroz Integral 1kg", "Granos", 120, 4.20, "Granos Selectos", "Estante D2"},
            {15, "Azúcar Refinada 1kg", "Endulzantes", 90, 2.80, "Dulces del Valle", "Estante D3"}
        };
        
        for (Object[] fila : datos) {
            modeloTabla.addRow(fila);
        }
    }
} 