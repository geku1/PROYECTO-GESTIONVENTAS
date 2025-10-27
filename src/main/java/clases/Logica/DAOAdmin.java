package clases.Logica;


import clases.Conexion;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

public class DAOAdmin {

    // ➕ Insertar producto
    public void insertarProducto(JTextField txtNombre, JTextField txtPrecio, JTextField txtStock) {
        Conexion conexion = new Conexion();
        Connection conn = conexion.establecerConexion();

        if (conn == null) {
            JOptionPane.showMessageDialog(null, "Error: No se pudo conectar con la base de datos");
            return;
        }

        String sql = "INSERT INTO PRODUCTO (nombre, precio, stock) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, txtNombre.getText());
            ps.setDouble(2, Double.parseDouble(txtPrecio.getText()));
            ps.setInt(3, Integer.parseInt(txtStock.getText()));
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "✅ Producto agregado correctamente");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al insertar producto: " + e.getMessage());
        }
    }

    // 🔍 Mostrar productos en JTable
    public void mostrarProductos(JTable tabla) {
        Conexion conexion = new Conexion();
        Connection conn = conexion.establecerConexion();

        DefaultTableModel modelo = new DefaultTableModel();
        TableRowSorter<TableModel> ordenar = new TableRowSorter<>(modelo);
        tabla.setRowSorter(ordenar);

        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Precio");
        modelo.addColumn("Stock");

        tabla.setModel(modelo);

        String sql = "SELECT * FROM PRODUCTO";

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Object[] fila = new Object[4];
                fila[0] = rs.getInt("id");
                fila[1] = rs.getString("nombre");
                fila[2] = rs.getDouble("precio");
                fila[3] = rs.getInt("stock");
                modelo.addRow(fila);
            }

            tabla.setModel(modelo);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al mostrar productos: " + e.getMessage());
        }
    }

    // ✏️ Modificar producto
    public void modificarProducto(JTextField id, JTextField nombre, JTextField precio, JTextField stock) {
        Conexion conexion = new Conexion();
        Connection conn = conexion.establecerConexion();

        String sql = "UPDATE PRODUCTO SET nombre=?, precio=?, stock=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombre.getText());
            ps.setDouble(2, Double.parseDouble(precio.getText()));
            ps.setInt(3, Integer.parseInt(stock.getText()));
            ps.setInt(4, Integer.parseInt(id.getText()));

            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "✅ Producto actualizado correctamente");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al modificar producto: " + e.getMessage());
        }
    }

    // ❌ Eliminar producto
    public void eliminarProducto(JTextField id) {
        Conexion conexion = new Conexion();
        Connection conn = conexion.establecerConexion();

        String sql = "DELETE FROM PRODUCTO WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, Integer.parseInt(id.getText()));
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "🗑️ Producto eliminado correctamente");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar producto: " + e.getMessage());
        }
    }

    public boolean validarAdmin(String USUARIO, String CONTRASEÑA) {
    Conexion conexion = new Conexion();
    Connection conn = conexion.establecerConexion();
    boolean esValido = false;

    if (conn != null) {
        String sql = "SELECT * FROM USUARIO WHERE USUARIO = ? AND CONTRASEÑA = ? AND ADMIN = 'SI'";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, USUARIO.trim());
            ps.setString(2, CONTRASEÑA.trim());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    esValido = true;
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al validar administrador: " + e.getMessage());
        } finally {
            try {
                if (conn != null && !conn.isClosed()) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    return esValido;
}
}