package Logica;
import java.sql.Connection; 
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {    
    private static final String URL = "jdbc:oracle:thin:@//localhost:1521/xe"; 
    private static final String USER = "USUARIO_AROM";
    private static final String PASSWORD = "aL533TEC5822";
    
    
    public Connection conectar() {
        Connection con = null;
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = (Connection) DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa!");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver no encontrado: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Error al conectarse: " + e.getMessage());
        }
        return con;
        
 }
    
public void desconectar(Connection connection) {
    try {
        if (connection != null && !connection.isClosed()) {
            connection.close();
            System.out.println("Conexión cerrada");
        }
    } catch (SQLException e) {
        System.out.println("Error al cerrar la conexión: " + e.getMessage());
    }
}

    


}
