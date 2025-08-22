package com.tambo.tambo.servicio;

import com.tambo.tambo.dao.UsuarioDAO;
import com.tambo.tambo.dao.impl.UsuarioDAOImpl;
import com.tambo.tambo.modelo.Usuario;

import java.util.List;

public class UsuarioServicio {
    private UsuarioDAO usuarioDAO;

    public UsuarioServicio() {
        this.usuarioDAO = new UsuarioDAOImpl();
    }

    public void registrarUsuario(Usuario usuario) {
        usuarioDAO.guardar(usuario);
    }

    public Usuario buscarPorId(int idUsuario) {
        return usuarioDAO.buscarPorId(idUsuario);
    }

    public Usuario buscarPorEmail(String email) {
        return usuarioDAO.buscarPorEmail(email);
    }

    public List<Usuario> listarUsuarios() {
        return usuarioDAO.listarTodos();
    }

    public void actualizarUsuario(Usuario usuario) {
        usuarioDAO.actualizar(usuario);
    }

    public void eliminarUsuario(int idUsuario) {
        usuarioDAO.eliminar(idUsuario);
    }
} 