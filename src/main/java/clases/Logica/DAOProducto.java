package clases.Logica;

import clases.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class DAOProducto {

    public static List<Producto> obtenerProductos() {
    List<Producto> productos = new ArrayList<>();

    try (Connection conn = new Conexion().establecerConexion()) {
        if (conn != null) {
            String sql = "SELECT * FROM PRODUCTO";
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Producto producto = new Producto();
                    producto.setId(rs.getInt("id"));
                    producto.setNombre(rs.getString("nombre"));
                    producto.setPrecio(rs.getDouble("precio"));
                    producto.setStock(rs.getInt("stock"));
                    productos.add(producto);
                }
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return productos;
}
}
