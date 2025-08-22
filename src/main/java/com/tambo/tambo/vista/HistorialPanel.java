package com.tambo.tambo.vista;

import com.tambo.tambo.modelo.Historial;
import com.tambo.tambo.servicio.HistorialServicio;
import com.tambo.tambo.util.ColorPalette;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class HistorialPanel extends JPanel {
    private JTable tablaHistorial;
    private DefaultTableModel modeloTabla;
    private HistorialServicio historialServicio;
    private int idUsuario;

    public HistorialPanel(int idUsuario) {
        this.idUsuario = idUsuario;
        this.historialServicio = new HistorialServicio();
        initializePanel();
        cargarHistorial();
    }

    private void initializePanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(ColorPalette.CREAM_WHITE);

        JLabel tituloLabel = new JLabel("Historial de Alertas y Descuentos");
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 24));
        tituloLabel.setForeground(ColorPalette.PRIMARY_PURPLE);
        tituloLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        String[] columnas = {"ID", "Tipo", "Fecha", "Descripción", "Usuario"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaHistorial = new JTable(modeloTabla);
        tablaHistorial.setRowHeight(30);
        tablaHistorial.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tablaHistorial.getTableHeader().setBackground(ColorPalette.PRIMARY_PURPLE);
        tablaHistorial.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(tablaHistorial);
        scrollPane.setBorder(BorderFactory.createLineBorder(ColorPalette.PRIMARY_PURPLE, 1));

        add(tituloLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void cargarHistorial() {
        modeloTabla.setRowCount(0);
        List<Historial> historiales = historialServicio.listarHistoriales();
        
        for (Historial historial : historiales) {
            Object[] fila = {
                historial.getIdHistorial(),
                historial.getTipo(),
                historial.getFecha(),
                historial.getDescripcion(),
                historial.getIdUsuario()
            };
            modeloTabla.addRow(fila);
        }
    }
} 