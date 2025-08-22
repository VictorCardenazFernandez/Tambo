package com.tambo.tambo.dao;

import com.tambo.tambo.modelo.Usuario;

public interface UsuarioDAO extends GenericDAO<Usuario> {
    Usuario buscarPorEmail(String email);
} 