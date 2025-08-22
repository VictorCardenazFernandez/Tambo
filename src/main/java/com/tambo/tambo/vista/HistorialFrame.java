package com.tambo.tambo.vista;

import com.tambo.tambo.modelo.Historial;
import com.tambo.tambo.servicio.HistorialServicio;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class HistorialFrame extends JFrame {
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private HistorialServicio historialServicio;
    private int idUsuario;

    public HistorialFrame(int idUsuario) {
        this.idUsuario = idUsuario;
        this.historialServicio = new HistorialServicio();
        setTitle("Historial de alertas y descuentos");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        modeloTabla = new DefaultTableModel(new Object[]{"ID", "Tipo", "Fecha", "Descripción"}, 0);
        tabla = new JTable(modeloTabla);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        cargarHistorial();
    }

    private void cargarHistorial() {
        modeloTabla.setRowCount(0);
        List<Historial> historial = historialServicio.listarHistorialPorUsuario(idUsuario);
        for (Historial h : historial) {
            modeloTabla.addRow(new Object[]{h.getIdHistorial(), h.getTipo(), h.getFecha(), h.getDescripcion()});
        }
    }
} 