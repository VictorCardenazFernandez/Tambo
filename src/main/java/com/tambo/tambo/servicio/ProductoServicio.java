package com.tambo.tambo.servicio;

import com.tambo.tambo.dao.ProductoDAO;
import com.tambo.tambo.dao.impl.ProductoDAOImpl;
import com.tambo.tambo.modelo.Producto;
import com.tambo.tambo.servicio.AlertaServicio;
import com.tambo.tambo.servicio.DescuentoServicio;
import com.tambo.tambo.servicio.HistorialServicio;
import com.tambo.tambo.util.Parametros;
import com.tambo.tambo.util.FechaUtil;
import com.tambo.tambo.modelo.Alerta;
import com.tambo.tambo.modelo.Descuento;
import com.tambo.tambo.modelo.Historial;
import java.time.LocalDate;
import java.time.LocalDateTime;

import java.util.List;

public class ProductoServicio {
    private ProductoDAO productoDAO;

    public ProductoServicio() {
        this.productoDAO = new ProductoDAOImpl();
    }

    public void registrarProducto(Producto producto) {
        productoDAO.guardar(producto);
    }

    public Producto buscarPorId(int idProducto) {
        return productoDAO.buscarPorId(idProducto);
    }

    public List<Producto> listarProductos() {
        return productoDAO.listarTodos();
    }

    public void actualizarProducto(Producto producto) {
        productoDAO.actualizar(producto);
    }

    public void eliminarProducto(int idProducto) {
        productoDAO.eliminar(idProducto);
    }

    public void procesarProductosPorVencer(int idUsuario) {
        Parametros parametros = Parametros.getInstancia();
        int diasAlerta = parametros.getDiasAlerta();
        double precioMinimo = parametros.getPrecioMinimo();
        AlertaServicio alertaServicio = new AlertaServicio();
        DescuentoServicio descuentoServicio = new DescuentoServicio();
        HistorialServicio historialServicio = new HistorialServicio();
        List<Producto> productos = listarProductos();
        for (Producto producto : productos) {
            if (FechaUtil.esProximoAVencer(producto.getFechaVencimiento(), diasAlerta)) {
                long diasRestantes = FechaUtil.diasEntre(LocalDate.now(), producto.getFechaVencimiento());
                double porcentajeDescuento = obtenerPorcentajeDescuento((int)diasRestantes, descuentoServicio);
                double precioConDescuento = producto.getPrecio() * (1 - porcentajeDescuento);
                if (precioConDescuento < precioMinimo) {
                    precioConDescuento = precioMinimo;
                }
                producto.setPrecioConDescuento(precioConDescuento);
                actualizarProducto(producto);
                String mensaje = "Producto '" + producto.getNombre() + "' por vencer en " + diasRestantes + " días. Descuento aplicado: " + (porcentajeDescuento*100) + "%";
                Alerta alerta = new Alerta(0, LocalDateTime.now(), mensaje, false, producto.getIdProducto(), idUsuario);
                alertaServicio.registrarAlerta(alerta);
                Historial historial = new Historial(0, "ALERTA_DESCUENTO", LocalDateTime.now(), mensaje, idUsuario);
                historialServicio.registrarHistorial(historial);
            }
        }
    }

    private double obtenerPorcentajeDescuento(int diasRestantes, DescuentoServicio descuentoServicio) {
        List<Descuento> descuentos = descuentoServicio.listarDescuentos();
        double porcentaje = 0.0;
        for (Descuento d : descuentos) {
            if (d.isActivo() && diasRestantes <= d.getRangoDias()) {
                if (d.getPorcentaje() > porcentaje) {
                    porcentaje = d.getPorcentaje() / 100.0;
                }
            }
        }
        return porcentaje;
    }
} 