package com.tambo.tambo.dao.impl;

import com.tambo.tambo.dao.HistorialDAO;
import com.tambo.tambo.modelo.Historial;
import com.tambo.tambo.util.Conexion;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class HistorialDAOImpl implements HistorialDAO {
    @Override
    public void guardar(Historial historial) {
        String sql = "INSERT INTO Historial (Tipo, Fecha, Descripcion, ID_Usuario) VALUES (?, ?, ?, ?)";
        try (Connection conexion = Conexion.getConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, historial.getTipo());
            ps.setTimestamp(2, Timestamp.valueOf(historial.getFecha()));
            ps.setString(3, historial.getDescripcion());
            ps.setInt(4, historial.getIdUsuario());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Historial buscarPorId(int idHistorial) {
        String sql = "SELECT * FROM Historial WHERE ID_Historial = ?";
        try (Connection conexion = Conexion.getConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idHistorial);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapearHistorial(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Historial> listarTodos() {
        List<Historial> lista = new ArrayList<>();
        String sql = "SELECT * FROM Historial";
        try (Connection conexion = Conexion.getConexion();
             Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapearHistorial(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public void actualizar(Historial historial) {
        String sql = "UPDATE Historial SET Tipo=?, Fecha=?, Descripcion=?, ID_Usuario=? WHERE ID_Historial=?";
        try (Connection conexion = Conexion.getConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, historial.getTipo());
            ps.setTimestamp(2, Timestamp.valueOf(historial.getFecha()));
            ps.setString(3, historial.getDescripcion());
            ps.setInt(4, historial.getIdUsuario());
            ps.setInt(5, historial.getIdHistorial());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(int idHistorial) {
        String sql = "DELETE FROM Historial WHERE ID_Historial = ?";
        try (Connection conexion = Conexion.getConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idHistorial);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Historial mapearHistorial(ResultSet rs) throws SQLException {
        Historial historial = new Historial();
        historial.setIdHistorial(rs.getInt("ID_Historial"));
        historial.setTipo(rs.getString("Tipo"));
        historial.setFecha(rs.getTimestamp("Fecha").toLocalDateTime());
        historial.setDescripcion(rs.getString("Descripcion"));
        historial.setIdUsuario(rs.getInt("ID_Usuario"));
        return historial;
    }
} 