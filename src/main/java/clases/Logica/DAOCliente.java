package clases.Logica;

import clases.Cliente;
import clases.Conexion;
import java.sql.*;
import java.sql.PreparedStatement;
import javax.swing.JComboBox;

public class DAOCliente {

    public int obtenerCodigoIdentificador(String tipo_dato) {
        switch (tipo_dato) {
            case "DNI":
                return 1;
            case "RUC":
                return 2;
            case "CARNET EXTRANJERIA":
                return 3;
            case "PASAPORTE":
                return 4;
            case "OTRO DOCUMENTO":
                return 5;
            default:
                return -1;
        }
    }

    public void guardarCliente(Cliente cliente) {
        Conexion conn = new Conexion();
        Connection con = conn.establecerConexion();
        try {
            String query = "INSERT INTO CLIENTES (nombre, email, telefono, id_tipo_documento, num_documento) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getEmail());
            ps.setString(3, cliente.getTelefono());
            ps.setInt(4, cliente.getId_tipo_documento());
            ps.setString(5, cliente.getNum_documento());
            ps.executeUpdate();
            System.out.println("Cliente guardado con éxito");

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error al guardar cliente: " + e.getMessage());
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public int obtenerIdCliente(String numDocumento) {
    Conexion conn = new Conexion();
    Connection con = conn.establecerConexion();
    int idCliente = -1;

    try {
        String query = "SELECT id_cliente FROM tbl_cliente WHERE num_documento = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, numDocumento);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            idCliente = rs.getInt("id_cliente");
            System.out.println("Id del cliente encontrado: " + idCliente);
        } else {
            System.out.println("Cliente no encontrado");
        }

    } catch (SQLException e) {
        e.printStackTrace();
        System.out.println("Error al obtener id del cliente: " + e.getMessage());
    } finally {
        try {
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    return idCliente;
    }
}
