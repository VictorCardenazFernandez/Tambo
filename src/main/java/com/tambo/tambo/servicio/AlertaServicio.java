package com.tambo.tambo.servicio;

import com.tambo.tambo.dao.AlertaDAO;
import com.tambo.tambo.dao.impl.AlertaDAOImpl;
import com.tambo.tambo.modelo.Alerta;

import java.util.List;

public class AlertaServicio {
    private AlertaDAO alertaDAO;

    public AlertaServicio() {
        this.alertaDAO = new AlertaDAOImpl();
    }

    public void registrarAlerta(Alerta alerta) {
        alertaDAO.guardar(alerta);
    }

    public Alerta buscarPorId(int idAlerta) {
        return alertaDAO.buscarPorId(idAlerta);
    }

    public List<Alerta> listarAlertas() {
        return alertaDAO.listarTodos();
    }

    public void actualizarAlerta(Alerta alerta) {
        alertaDAO.actualizar(alerta);
    }

    public void eliminarAlerta(int idAlerta) {
        alertaDAO.eliminar(idAlerta);
    }

    public void marcarComoLeida(int idAlerta) {
        Alerta alerta = buscarPorId(idAlerta);
        if (alerta != null) {
            alerta.setLeida(true);
            actualizarAlerta(alerta);
        }
    }

    public List<Alerta> listarNoLeidasPorUsuario(int idUsuario) {
        List<Alerta> todas = listarAlertas();
        List<Alerta> noLeidas = new java.util.ArrayList<>();
        for (Alerta alerta : todas) {
            if (!alerta.isLeida() && alerta.getIdUsuario() == idUsuario) {
                noLeidas.add(alerta);
            }
        }
        return noLeidas;
    }
} 