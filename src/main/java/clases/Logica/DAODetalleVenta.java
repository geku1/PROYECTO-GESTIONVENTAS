package clases.Logica;

import clases.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DAODetalleVenta {

    public boolean guardarDetalleVenta(int idVenta, int idProducto, int cantidad, double subtotal) {
        Conexion conn = new Conexion();
        Connection con = conn.establecerConexion();
        String query = "INSERT INTO DETALLE_VENTA (id_venta, id_producto, cantidad, subtotal) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1, idVenta);
            pst.setInt(2, idProducto);
            pst.setInt(3, cantidad);
            pst.setDouble(4, subtotal);

            pst.executeUpdate();
            System.out.println("✅ Detalle de venta guardado correctamente.");
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Error al guardar detalle de venta: " + e.getMessage());
            return false;
        } finally {
            try {
                if (con != null) con.close();
            } catch (SQLException ex) {
                System.out.println("⚠️ Error al cerrar conexión: " + ex.getMessage());
            }
        }
    }
}
