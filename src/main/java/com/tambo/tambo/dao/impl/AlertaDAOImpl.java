package com.tambo.tambo.dao.impl;

import com.tambo.tambo.dao.AlertaDAO;
import com.tambo.tambo.modelo.Alerta;
import com.tambo.tambo.util.Conexion;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AlertaDAOImpl implements AlertaDAO {
    @Override
    public void guardar(Alerta alerta) {
        String sql = "INSERT INTO Alerta (Fecha, Mensaje, Leida, ID_Producto, ID_Usuario) VALUES (?, ?, ?, ?, ?)";
        try (Connection conexion = Conexion.getConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setTimestamp(1, Timestamp.valueOf(alerta.getFecha()));
            ps.setString(2, alerta.getMensaje());
            ps.setBoolean(3, alerta.isLeida());
            ps.setInt(4, alerta.getIdProducto());
            ps.setInt(5, alerta.getIdUsuario());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Alerta buscarPorId(int idAlerta) {
        String sql = "SELECT * FROM Alerta WHERE ID_Alerta = ?";
        try (Connection conexion = Conexion.getConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idAlerta);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapearAlerta(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Alerta> listarTodos() {
        List<Alerta> lista = new ArrayList<>();
        String sql = "SELECT * FROM Alerta";
        try (Connection conexion = Conexion.getConexion();
             Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapearAlerta(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public void actualizar(Alerta alerta) {
        String sql = "UPDATE Alerta SET Fecha=?, Mensaje=?, Leida=?, ID_Producto=?, ID_Usuario=? WHERE ID_Alerta=?";
        try (Connection conexion = Conexion.getConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setTimestamp(1, Timestamp.valueOf(alerta.getFecha()));
            ps.setString(2, alerta.getMensaje());
            ps.setBoolean(3, alerta.isLeida());
            ps.setInt(4, alerta.getIdProducto());
            ps.setInt(5, alerta.getIdUsuario());
            ps.setInt(6, alerta.getIdAlerta());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(int idAlerta) {
        String sql = "DELETE FROM Alerta WHERE ID_Alerta = ?";
        try (Connection conexion = Conexion.getConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idAlerta);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Alerta mapearAlerta(ResultSet rs) throws SQLException {
        Alerta alerta = new Alerta();
        alerta.setIdAlerta(rs.getInt("ID_Alerta"));
        alerta.setFecha(rs.getTimestamp("Fecha").toLocalDateTime());
        alerta.setMensaje(rs.getString("Mensaje"));
        alerta.setLeida(rs.getBoolean("Leida"));
        alerta.setIdProducto(rs.getInt("ID_Producto"));
        alerta.setIdUsuario(rs.getInt("ID_Usuario"));
        return alerta;
    }
} 