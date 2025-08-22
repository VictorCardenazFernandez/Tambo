package com.tambo.tambo.dao.impl;

import com.tambo.tambo.dao.DescuentoDAO;
import com.tambo.tambo.modelo.Descuento;
import com.tambo.tambo.util.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DescuentoDAOImpl implements DescuentoDAO {
    @Override
    public void guardar(Descuento descuento) {
        String sql = "INSERT INTO Descuento (Rango_dias, Porcentaje, Activo) VALUES (?, ?, ?)";
        try (Connection conexion = Conexion.getConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, descuento.getRangoDias());
            ps.setDouble(2, descuento.getPorcentaje());
            ps.setBoolean(3, descuento.isActivo());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Descuento buscarPorId(int idDescuento) {
        String sql = "SELECT * FROM Descuento WHERE ID_Descuento = ?";
        try (Connection conexion = Conexion.getConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idDescuento);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapearDescuento(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Descuento> listarTodos() {
        List<Descuento> lista = new ArrayList<>();
        String sql = "SELECT * FROM Descuento";
        try (Connection conexion = Conexion.getConexion();
             Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapearDescuento(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public void actualizar(Descuento descuento) {
        String sql = "UPDATE Descuento SET Rango_dias=?, Porcentaje=?, Activo=? WHERE ID_Descuento=?";
        try (Connection conexion = Conexion.getConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, descuento.getRangoDias());
            ps.setDouble(2, descuento.getPorcentaje());
            ps.setBoolean(3, descuento.isActivo());
            ps.setInt(4, descuento.getIdDescuento());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(int idDescuento) {
        String sql = "DELETE FROM Descuento WHERE ID_Descuento = ?";
        try (Connection conexion = Conexion.getConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idDescuento);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Descuento mapearDescuento(ResultSet rs) throws SQLException {
        Descuento descuento = new Descuento();
        descuento.setIdDescuento(rs.getInt("ID_Descuento"));
        descuento.setRangoDias(rs.getInt("Rango_dias"));
        descuento.setPorcentaje(rs.getDouble("Porcentaje"));
        descuento.setActivo(rs.getBoolean("Activo"));
        return descuento;
    }
} 