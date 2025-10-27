    package clases.Logica;

import clases.*;
import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

public class DAOUsuario {

    public boolean validarUsuario(String USUARIO, String CONTRASEÑA) {
        Conexion conexion = new Conexion();
        Connection conn = conexion.establecerConexion();
        boolean validado = false;

        if (conn != null) {
            String sql = "SELECT * FROM USUARIO WHERE USUARIO = ? AND CONTRASEÑA = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, USUARIO);
                ps.setString(2, CONTRASEÑA);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        validado = true;
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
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
        return validado;
    }

    
}
