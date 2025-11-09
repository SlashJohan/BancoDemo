import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static final String URL ="jdbc:sqlserver://localhost\\SQLEXPRESS;databaseName=BancoDemo;integratedSecurity=true;encrypt=false;";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println(" Conexión exitosa a BancoDemo (SQL Express).");
            }
        } catch (SQLException e) {
            System.err.println(" Error de conexión: " + e.getMessage());
        }
    }
}
