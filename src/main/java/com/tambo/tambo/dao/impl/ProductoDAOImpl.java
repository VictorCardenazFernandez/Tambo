package com.tambo.tambo.dao.impl;

import com.tambo.tambo.dao.ProductoDAO;
import com.tambo.tambo.modelo.Producto;
import com.tambo.tambo.util.Conexion;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAOImpl implements ProductoDAO {
    @Override
    public void guardar(Producto producto) {
        String sql = "INSERT INTO Producto (Nombre, Fecha_vencimiento, Precio, Precio_con_descuento, Fecha_actualizacion, Cantidad, Descripcion, Marca, ID_Descuento) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conexion = Conexion.getConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, producto.getNombre());
            ps.setDate(2, Date.valueOf(producto.getFechaVencimiento()));
            ps.setDouble(3, producto.getPrecio());
            ps.setDouble(4, producto.getPrecioConDescuento());
            ps.setDate(5, Date.valueOf(producto.getFechaActualizacion()));
            ps.setInt(6, producto.getCantidad());
            ps.setString(7, producto.getDescripcion());
            ps.setString(8, producto.getMarca());
            ps.setInt(9, producto.getIdDescuento());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Producto buscarPorId(int idProducto) {
        String sql = "SELECT * FROM Producto WHERE ID_Producto = ?";
        try (Connection conexion = Conexion.getConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapearProducto(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Producto> listarTodos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM Producto";
        try (Connection conexion = Conexion.getConexion();
             Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapearProducto(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public void actualizar(Producto producto) {
        String sql = "UPDATE Producto SET Nombre=?, Fecha_vencimiento=?, Precio=?, Precio_con_descuento=?, Fecha_actualizacion=?, Cantidad=?, Descripcion=?, Marca=?, ID_Descuento=? WHERE ID_Producto=?";
        try (Connection conexion = Conexion.getConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, producto.getNombre());
            ps.setDate(2, Date.valueOf(producto.getFechaVencimiento()));
            ps.setDouble(3, producto.getPrecio());
            ps.setDouble(4, producto.getPrecioConDescuento());
            ps.setDate(5, Date.valueOf(producto.getFechaActualizacion()));
            ps.setInt(6, producto.getCantidad());
            ps.setString(7, producto.getDescripcion());
            ps.setString(8, producto.getMarca());
            ps.setInt(9, producto.getIdDescuento());
            ps.setInt(10, producto.getIdProducto());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(int idProducto) {
        String sql = "DELETE FROM Producto WHERE ID_Producto = ?";
        try (Connection conexion = Conexion.getConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Producto mapearProducto(ResultSet rs) throws SQLException {
        Producto producto = new Producto();
        producto.setIdProducto(rs.getInt("ID_Producto"));
        producto.setNombre(rs.getString("Nombre"));
        producto.setFechaVencimiento(rs.getDate("Fecha_vencimiento").toLocalDate());
        producto.setPrecio(rs.getDouble("Precio"));
        producto.setPrecioConDescuento(rs.getDouble("Precio_con_descuento"));
        producto.setFechaActualizacion(rs.getDate("Fecha_actualizacion").toLocalDate());
        producto.setCantidad(rs.getInt("Cantidad"));
        producto.setDescripcion(rs.getString("Descripcion"));
        producto.setMarca(rs.getString("Marca"));
        producto.setIdDescuento(rs.getInt("ID_Descuento"));
        return producto;
    }
} 