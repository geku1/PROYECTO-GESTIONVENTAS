package clases.Logica;

import clases.Cliente;
import clases.Conexion;
import java.sql.*;

public class DAOCliente {

    // ================================
    // (Ya no se usa, solo se deja por compatibilidad)
    // ================================
    public int obtenerCodigoIdentificador(String tipo_dato) {
        switch (tipo_dato) {
            case "DNI": return 1;
            case "RUC": return 2;
            case "CARNET EXTRANJERIA": return 3;
            case "PASAPORTE": return 4;
            case "OTRO DOCUMENTO": return 5;
            default: return -1;
        }
    }
/*
    // ================================
    // (Ya no se usa, pero no lo elimino)
    // ================================
    public void guardarCliente(Cliente cliente) {
        Conexion conn = new Conexion();
        Connection con = conn.establecerConexion();
        try {
            String query = "INSERT INTO CLIENTES (nombre, email, telefono, id_tipo_documento, num_documento) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getCorreo());
            ps.setString(3, cliente.getTelefono());
            ps.setInt(4, cliente.getId_tipo_documento());
            ps.setString(5, cliente.getNum_documento());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { con.close(); } catch (SQLException e) {}
        }
    }
*/
    // ================================
    // NUEVO: Guardar cliente SIN documento
    // ================================
    public void guardarClienteSinDocumento(Cliente cliente) {
        Conexion conn = new Conexion();
        Connection con = conn.establecerConexion();
        try {
            String query = "INSERT INTO CLIENTES (nombre, correo, telefono) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getCorreo());
            ps.setString(3, cliente.getTelefono());
            ps.executeUpdate();
            System.out.println("Cliente registrado sin documento.");
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { con.close(); } catch (SQLException e) {}
        }
    }

    // ================================
    // NUEVO: Obtener último cliente registrado
    // ================================
    public int obtenerUltimoIdCliente() {
        Conexion conn = new Conexion();
        Connection con = conn.establecerConexion();
        int id = -1;
        try {
            String query = "SELECT MAX(id) AS id FROM CLIENTES";  // <-- AQUÍ EL CAMBIO
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                id = rs.getInt("id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
            }
        }
        return id;
    }
}