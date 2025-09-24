package controller;

import model.Usuario;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Controlador para gestión de usuarios.
 * <p>
 * Permite registrar, editar, eliminar, listar y autenticar usuarios en el sistema.
 */
public class UsuarioController {
    private ArrayList<Usuario> usuarios = new ArrayList<>();

    /**
     * Carga usuarios de demostración (admin y cliente) en la lista de usuarios.
     */
    public void cargarUsuariosDemo() {
    Usuario admin = new Usuario("admin", "admin123", "ADMIN");
    Usuario cliente = new Usuario("cliente", "cliente123", "CLIENTE");
    cliente.setDinero(100.0); // Dinero inicial para el cliente
    usuarios.add(admin);
    usuarios.add(cliente);
    }

    /**
     * Realiza el proceso de login solicitando usuario y contraseña por consola.
     * @param scanner Scanner para leer entradas del usuario.
     * @return Usuario autenticado o null si las credenciales son incorrectas.
     */
    public Usuario login(Scanner scanner) {
        System.out.print("Usuario: ");
        String nombre = scanner.nextLine();
        System.out.print("Contraseña: ");
        String password = scanner.nextLine();
        for (Usuario u : usuarios) {
            if (u.getNombre().equals(nombre) && u.getPassword().equals(password)) {
                System.out.println("Login exitoso como " + u.getRol());
                System.out.println("Dinero disponible: " + u.getDinero());
                return u;
            }
        }
        System.out.println("Credenciales incorrectas.");
        return null;
    }

    /**
     * Registra un nuevo usuario solicitando datos por consola.
     * @param scanner Scanner para leer entradas del usuario.
     */
    public void registrarUsuario(Scanner scanner) {
        System.out.print("Nombre de usuario: ");
        String nombre = scanner.nextLine();
        if (buscarUsuario(nombre) != null) {
            System.out.println("El usuario ya existe. No se puede registrar.");
            return;
        }
        System.out.print("Contraseña: ");
        String password = scanner.nextLine();
        System.out.print("Rol (ADMIN/CLIENTE): ");
        String rol = scanner.nextLine().toUpperCase();
        if (!rol.equals("ADMIN") && !rol.equals("CLIENTE")) {
            System.out.println("Rol inválido. Debe ser ADMIN o CLIENTE.");
            return;
        }
        System.out.print("Dinero inicial: ");
        double dinero = 0.0;
        try {
            dinero = Double.parseDouble(scanner.nextLine());
            if (dinero < 0) {
                System.out.println("El dinero inicial no puede ser negativo.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Valor de dinero inválido. Se asigna 0 por defecto.");
        }
        Usuario nuevoUsuario = new Usuario(nombre, password, rol);
        nuevoUsuario.setDinero(dinero);
        usuarios.add(nuevoUsuario);
        System.out.println("Usuario registrado exitosamente con dinero inicial: " + nuevoUsuario.getDinero());
    }

    /**
     * Muestra el menú CRUD para gestionar usuarios (listar, crear, editar, eliminar).
     * @param scanner Scanner para leer entradas del usuario.
     */
    public void menuCRUD(Scanner scanner) {
        while (true) {
            System.out.println("\n--- CRUD Usuarios ---");
            System.out.println("1. Listar usuarios");
            System.out.println("2. Crear usuario");
            System.out.println("3. Editar usuario");
            System.out.println("4. Eliminar usuario");
            System.out.println("5. Volver");
            System.out.print("Seleccione una opción: ");
            String opcion = scanner.nextLine();
            switch (opcion) {
                case "1": listarUsuarios(); break;
                case "2": registrarUsuario(scanner); break;
                case "3": editarUsuario(scanner); break;
                case "4": eliminarUsuario(scanner); break;
                case "5": return;
                default: System.out.println("Opción inválida.");
            }
        }
    }

    /**
     * Lista todos los usuarios registrados en el sistema.
     */
    public void listarUsuarios() {
        System.out.println("\nUsuarios:");
        for (Usuario u : usuarios) {
            System.out.println("Usuario: " + u.getNombre() + " | Clave: " + u.getPassword() + " | Rol: " + u.getRol() + " | Dinero: " + u.getDinero());
        }
    }

    /**
     * Permite editar los datos de un usuario existente.
     * @param scanner Scanner para leer entradas del usuario.
     */
    public void editarUsuario(Scanner scanner) {
        System.out.print("Nombre de usuario a editar: ");
        String nombre = scanner.nextLine();
        if (nombre.trim().isEmpty()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }
        Usuario u = buscarUsuario(nombre);
        if (u == null) {
            System.out.println("Usuario no encontrado. Verifica el nombre ingresado.");
            return;
        }
        System.out.print("Nuevo nombre (actual: " + u.getNombre() + "): ");
        String nuevoNombre = scanner.nextLine();
        if (!nuevoNombre.isEmpty()) u.setNombre(nuevoNombre);
        System.out.print("Nueva contraseña: ");
        String nuevaPass = scanner.nextLine();
        if (!nuevaPass.isEmpty()) u.setPassword(nuevaPass);
        System.out.print("Nuevo rol (ADMIN/CLIENTE): ");
        String nuevoRol = scanner.nextLine().toUpperCase();
        if (nuevoRol.equals("ADMIN") || nuevoRol.equals("CLIENTE")) {
            u.setRol(nuevoRol);
        } else if (!nuevoRol.isEmpty()) {
            System.out.println("Rol inválido. Debe ser ADMIN o CLIENTE.");
        }
        System.out.println("Usuario actualizado.");
    }

    /**
     * Elimina un usuario del sistema.
     * @param scanner Scanner para leer entradas del usuario.
     */
    public void eliminarUsuario(Scanner scanner) {
        System.out.print("Nombre de usuario a eliminar: ");
        String nombre = scanner.nextLine();
        if (nombre.trim().isEmpty()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }
        Usuario u = buscarUsuario(nombre);
        if (u == null) {
            System.out.println("Usuario no encontrado. Verifica el nombre ingresado.");
            return;
        }
        usuarios.remove(u);
        System.out.println("Usuario eliminado.");
    }

    /**
     * Busca un usuario por nombre.
     * @param nombre Nombre del usuario a buscar.
     * @return Instancia de Usuario si existe, null si no se encuentra.
     */
    public Usuario buscarUsuario(String nombre) {
        for (Usuario u : usuarios) {
            if (u.getNombre().equals(nombre)) return u;
        }
        return null;
    }
}
