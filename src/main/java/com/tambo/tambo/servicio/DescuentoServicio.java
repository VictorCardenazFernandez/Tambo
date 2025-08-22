package com.tambo.tambo.servicio;

import com.tambo.tambo.dao.DescuentoDAO;
import com.tambo.tambo.dao.impl.DescuentoDAOImpl;
import com.tambo.tambo.modelo.Descuento;

import java.util.List;

public class DescuentoServicio {
    private DescuentoDAO descuentoDAO;

    public DescuentoServicio() {
        this.descuentoDAO = new DescuentoDAOImpl();
    }

    public void registrarDescuento(Descuento descuento) {
        descuentoDAO.guardar(descuento);
    }

    public Descuento buscarPorId(int idDescuento) {
        return descuentoDAO.buscarPorId(idDescuento);
    }

    public List<Descuento> listarDescuentos() {
        return descuentoDAO.listarTodos();
    }

    public void actualizarDescuento(Descuento descuento) {
        descuentoDAO.actualizar(descuento);
    }

    public void eliminarDescuento(int idDescuento) {
        descuentoDAO.eliminar(idDescuento);
    }
} 