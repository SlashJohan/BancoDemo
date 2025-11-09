import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ClienteDAO dao = new ClienteDAO();

        System.out.println("=== Registro de Cliente ===");
        System.out.print("Tipo de documento (CC, TI, CFI, etc.): ");
        String tipoDocumento = sc.nextLine();
        System.out.print("Documento: ");
        String documento = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Primer apellido: ");
        String primerApellido = sc.nextLine();
        System.out.print("Segundo apellido: ");
        String segundoApellido = sc.nextLine();

        Cliente cliente = new Cliente(tipoDocumento, documento, nombre, primerApellido, segundoApellido);
        boolean exito = dao.insertarCliente(cliente);

        if (exito) {
            System.out.println(" Cliente insertado correctamente en la base de datos.");
        } else {
            System.out.println(" No se pudo insertar el cliente (revisa si el documento ya existe).");
        }

        sc.close();
    }
}
