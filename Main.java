import controller.UsuarioController;
import controller.VideojuegoController;
import controller.VentaController;
import model.Usuario;
import java.util.Scanner;

/**
 * Sistema de tienda de videojuegos - Patrón MVC
 * <p>
 * Este programa implementa una tienda de videojuegos con gestión de usuarios, ventas y videojuegos.
 * Utiliza el patrón Modelo-Vista-Controlador (MVC).
 */
public class Main {

    /**
     * Método principal que inicia la aplicación de la tienda de videojuegos.
     * @param args Argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        UsuarioController usuarioController = new UsuarioController();
        VideojuegoController videojuegoController = new VideojuegoController();
        VentaController ventaController = new VentaController();
        Scanner scanner = new Scanner(System.in);
        Usuario usuarioActual = null;

    usuarioController.cargarUsuariosDemo();
    videojuegoController.cargarVideojuegosDemo();

    // Imprimir usuarios demo para pruebas
    System.out.println("\nUsuarios de prueba disponibles:");
    usuarioController.listarUsuarios();

    System.out.println("Bienvenido al sistema de tienda de videojuegos (MVC)");
        while (true) {
            if (usuarioActual == null) {
                System.out.println("\n1. Iniciar sesión\n2. Registrarse\n3. Salir");
                System.out.print("Seleccione una opción: ");
                String opcion = scanner.nextLine();
                switch (opcion) {
                    case "1":
                        usuarioActual = usuarioController.login(scanner);
                        break;
                    case "2":
                        usuarioController.registrarUsuario(scanner);
                        break;
                    case "3":
                        System.out.println("¡Hasta luego!");
                        return;
                    default:
                        System.out.println("Opción inválida.");
                }
            } else if (usuarioActual.getRol().equals("ADMIN")) {
                System.out.println("\n--- Menú Administrador ---");
                System.out.println("1. Gestionar usuarios");
                System.out.println("2. Gestionar videojuegos");
                System.out.println("3. Ver historial de ventas");
                System.out.println("4. Consultar dinero disponible");
                System.out.println("5. Cerrar sesión");
                System.out.print("Seleccione una opción: ");
                String opcion = scanner.nextLine();
                switch (opcion) {
                    case "1": usuarioController.menuCRUD(scanner); break;
                    case "2": videojuegoController.menuCRUD(scanner); break;
                    case "3": ventaController.mostrarHistorial(); break;
                    case "4":
                        System.out.println("Dinero disponible (admin): " + usuarioActual.getDinero());
                        break;
                    case "5": usuarioActual = null; break;
                    default: System.out.println("Opción inválida.");
                }
            } else {
                System.out.println("\n--- Menú Cliente ---");
                System.out.println("1. Ver videojuegos disponibles");
                System.out.println("2. Comprar videojuego");
                System.out.println("3. Ver mi historial de compras");
                System.out.println("4. Consultar dinero disponible");
                System.out.println("5. Cerrar sesión");
                System.out.print("Seleccione una opción: ");
                String opcion = scanner.nextLine();
                switch (opcion) {
                    case "1": videojuegoController.listarVideojuegos(); break;
                    case "2":
                        ventaController.realizarVenta(scanner, usuarioActual, videojuegoController, usuarioController);
                        System.out.println("Dinero disponible (cliente): " + usuarioActual.getDinero());
                        break;
                    case "3": ventaController.mostrarHistorialUsuario(usuarioActual); break;
                    case "4":
                        System.out.println("Dinero disponible (cliente): " + usuarioActual.getDinero());
                        break;
                    case "5": usuarioActual = null; break;
                    default: System.out.println("Opción inválida.");
                }
            }
        }
    }
}
