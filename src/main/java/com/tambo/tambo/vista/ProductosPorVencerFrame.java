package com.tambo.tambo.vista;

import com.tambo.tambo.modelo.Producto;
import com.tambo.tambo.servicio.ProductoServicio;
import com.tambo.tambo.util.Parametros;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class ProductosPorVencerFrame extends JFrame {
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private ProductoServicio productoServicio;
    private int idUsuario;

    public ProductosPorVencerFrame(int idUsuario) {
        this.idUsuario = idUsuario;
        this.productoServicio = new ProductoServicio();
        setTitle("Productos próximos a vencer");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        modeloTabla = new DefaultTableModel(new Object[]{"ID", "Nombre", "Fecha Vencimiento", "Precio", "Precio con Descuento", "Cantidad", "Marca"}, 0);
        tabla = new JTable(modeloTabla);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JButton btnProcesar = new JButton("Procesar productos por vencer");
        btnProcesar.addActionListener((ActionEvent e) -> {
            productoServicio.procesarProductosPorVencer(idUsuario);
            cargarProductosPorVencer();
            JOptionPane.showMessageDialog(this, "Procesamiento completado.");
        });
        add(btnProcesar, BorderLayout.SOUTH);

        cargarProductosPorVencer();
    }

    private void cargarProductosPorVencer() {
        modeloTabla.setRowCount(0);
        Parametros parametros = Parametros.getInstancia();
        int diasAlerta = parametros.getDiasAlerta();
        List<Producto> productos = productoServicio.listarProductos();
        for (Producto p : productos) {
            if (p.getFechaVencimiento() != null && p.getFechaVencimiento().isAfter(java.time.LocalDate.now().minusDays(1))) {
                long dias = java.time.temporal.ChronoUnit.DAYS.between(java.time.LocalDate.now(), p.getFechaVencimiento());
                if (dias >= 0 && dias <= diasAlerta) {
                    modeloTabla.addRow(new Object[]{p.getIdProducto(), p.getNombre(), p.getFechaVencimiento(), p.getPrecio(), p.getPrecioConDescuento(), p.getCantidad(), p.getMarca()});
                }
            }
        }
    }
} 