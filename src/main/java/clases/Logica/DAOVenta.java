package clases.Logica;

import clases.CVenta;
import clases.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DAOVenta {

    public int obtenerCodigoMetodoPago(String tipo_metodo_pago) {
        switch (tipo_metodo_pago) {
            case "YAPE": return 1;
            case "PLIN": return 2;
            case "TRANSFERENCIA": return 3;
            case "TARJETA DE DEBITO": return 4;
            case "TARJETA DE CREDITO": return 5;
            default: return -1;
        }
    }

    public void guardarVenta(CVenta venta) {
        Conexion conn = new Conexion();
        Connection con = conn.establecerConexion();

        try {
            
            String sql = "INSERT INTO VENTA (sub_total, igv, total, id_cliente, id_metodo_pago) "
                       + "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, venta.getSub_total());
            ps.setDouble(2, venta.getIgv());
            ps.setDouble(3, venta.getTotal());
            ps.setInt(4, venta.getId_cliente());
            ps.setInt(5, venta.getId_metodo_pago());

            ps.executeUpdate();
            System.out.println("Venta registrada correctamente.");

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { con.close(); } catch (SQLException e) {}
        }
    }
}