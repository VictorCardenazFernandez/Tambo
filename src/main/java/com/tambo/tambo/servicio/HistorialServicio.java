package com.tambo.tambo.servicio;

import com.tambo.tambo.dao.HistorialDAO;
import com.tambo.tambo.dao.impl.HistorialDAOImpl;
import com.tambo.tambo.modelo.Historial;

import java.util.List;

public class HistorialServicio {
    private HistorialDAO historialDAO;

    public HistorialServicio() {
        this.historialDAO = new HistorialDAOImpl();
    }

    public void registrarHistorial(Historial historial) {
        historialDAO.guardar(historial);
    }

    public Historial buscarPorId(int idHistorial) {
        return historialDAO.buscarPorId(idHistorial);
    }

    public List<Historial> listarHistoriales() {
        return historialDAO.listarTodos();
    }

    public void actualizarHistorial(Historial historial) {
        historialDAO.actualizar(historial);
    }

    public void eliminarHistorial(int idHistorial) {
        historialDAO.eliminar(idHistorial);
    }

    public List<Historial> listarHistorialPorUsuario(int idUsuario) {
        List<Historial> todos = listarHistoriales();
        List<Historial> resultado = new java.util.ArrayList<>();
        for (Historial h : todos) {
            if (h.getIdUsuario() == idUsuario) {
                resultado.add(h);
            }
        }
        return resultado;
    }
} 