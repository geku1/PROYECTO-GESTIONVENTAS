
package clases;
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class Conexion {

    Connection conectar = null;

    public String usuario = "postgres";
    public String contraseña = "31311624";
    public String bd = "PROYECTO";
    public String ip = "localhost";
    public String puerto = "5432";
    
    
   public Connection establecerConexion() {
        try {
            // Cadena de conexión para PostgreSQL
            String cadena = "jdbc:postgresql://" + ip + ":" + puerto + "/" + bd;
            
            // Establecer conexión
            conectar = DriverManager.getConnection(cadena, usuario, contraseña);
            
            JOptionPane.showMessageDialog(null, "✅ Conexión con PostgreSQL completada");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "❌ Error al conectar con PostgreSQL:\n" + e.toString());
        }
        return conectar;
    }
}
