package com.tambo.tambo.vista;

import com.tambo.tambo.modelo.Producto;
import com.tambo.tambo.servicio.ProductoServicio;
import com.tambo.tambo.util.ColorPalette;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProductosPorVencerPanel extends JPanel {
    private JTable tablaProductos;
    private DefaultTableModel modeloTabla;
    private ProductoServicio productoServicio;
    private int idUsuario;

    public ProductosPorVencerPanel(int idUsuario) {
        this.idUsuario = idUsuario;
        this.productoServicio = new ProductoServicio();
        initializePanel();
        cargarProductosPorVencer();
    }

    private void initializePanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(ColorPalette.CREAM_WHITE);

        JLabel tituloLabel = new JLabel("Productos Próximos a Vencer");
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 24));
        tituloLabel.setForeground(ColorPalette.PRIMARY_PURPLE);
        tituloLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        String[] columnas = {"ID", "Nombre", "Descripción", "Precio", "Cantidad", "Fecha Vencimiento", "Marca"};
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

        add(tituloLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void cargarProductosPorVencer() {
        modeloTabla.setRowCount(0);
        List<Producto> productos = productoServicio.listarProductos();
        
        for (Producto producto : productos) {
            Object[] fila = {
                producto.getIdProducto(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecio(),
                producto.getCantidad(),
                producto.getFechaVencimiento(),
                producto.getMarca()
            };
            modeloTabla.addRow(fila);
        }
    }
} 