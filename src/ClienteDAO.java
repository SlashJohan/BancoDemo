import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class ClienteDAO {

    public boolean insertarCliente(Cliente cliente) {
        String sql = "{CALL sp_insertar_cliente(?, ?, ?, ?, ?, ?, ?, ?)}";

        try (Connection conn = ConexionDB.getConnection();
             CallableStatement stmt = conn.prepareCall(sql)) {

            // Parámetros de entrada
            stmt.setString(1, cliente.getDocumento());
            stmt.setString(2, cliente.getTipoDocumento());
            stmt.setString(3, cliente.getNombre());
            stmt.setString(4, cliente.getPrimerApellido());
            stmt.setString(5, cliente.getSegundoApellido());

            // Parámetros de salida
            stmt.registerOutParameter(6, Types.INTEGER);   // @o_codigo_cliente
            stmt.registerOutParameter(7, Types.VARCHAR);   // @o_Exito
            stmt.registerOutParameter(8, Types.VARCHAR);   // @o_Mensaje

            // Ejecutar SP
            stmt.execute();

            // Leo los valores de salida
            int codigoGenerado = stmt.getInt(6);
            String exito = stmt.getString(7);
            String mensaje = stmt.getString(8);

            System.out.println(" Resultado del procedimiento:");
            System.out.println("  - Éxito: " + exito);
            System.out.println("  - Mensaje: " + mensaje);

            if ("1".equals(exito)) {
                System.out.println(" Cliente insertado correctamente con código: " + codigoGenerado);
                return true;
            } else {
                System.out.println(" No se pudo insertar el cliente.");
                return false;
            }

        } catch (SQLException e) {
            System.err.println(" Error al ejecutar sp_insertar_cliente: " + e.getMessage());
            return false;
        }
    }
}
