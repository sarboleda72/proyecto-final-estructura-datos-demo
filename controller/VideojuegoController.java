package controller;

import model.Videojuego;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Controlador para gestión de videojuegos.
 * <p>
 * Permite crear, editar, eliminar y listar videojuegos en el sistema.
 */
public class VideojuegoController {
    private ArrayList<Videojuego> videojuegos = new ArrayList<>();
    private int nextId = 1;

    /**
     * Carga videojuegos de demostración en la lista de videojuegos.
     */
    public void cargarVideojuegosDemo() {
        videojuegos.add(new Videojuego(nextId++, "FIFA 23", 59.99));
        videojuegos.add(new Videojuego(nextId++, "Minecraft", 29.99));
    }

    /**
     * Muestra el menú CRUD para gestionar videojuegos (listar, crear, editar, eliminar).
     * @param scanner Scanner para leer entradas del usuario.
     */
    public void menuCRUD(Scanner scanner) {
        while (true) {
            System.out.println("\n--- CRUD Videojuegos ---");
            System.out.println("1. Listar videojuegos");
            System.out.println("2. Crear videojuego");
            System.out.println("3. Editar videojuego");
            System.out.println("4. Eliminar videojuego");
            System.out.println("5. Volver");
            System.out.print("Seleccione una opción: ");
            String opcion = scanner.nextLine();
            switch (opcion) {
                case "1": listarVideojuegos(); break;
                case "2": crearVideojuego(scanner); break;
                case "3": editarVideojuego(scanner); break;
                case "4": eliminarVideojuego(scanner); break;
                case "5": return;
                default: System.out.println("Opción inválida.");
            }
        }
    }

    /**
     * Lista todos los videojuegos disponibles en el sistema.
     */
    public void listarVideojuegos() {
        System.out.println("\nVideojuegos disponibles:");
        for (Videojuego v : videojuegos) {
            System.out.println(v);
        }
    }

    /**
     * Permite crear un nuevo videojuego solicitando datos por consola.
     * @param scanner Scanner para leer entradas del usuario.
     */
    public void crearVideojuego(Scanner scanner) {
        System.out.print("Nombre del videojuego: ");
        String nombre = scanner.nextLine();
        if (nombre.trim().isEmpty()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }
        System.out.print("Precio: ");
        double precio;
        String precioStr = scanner.nextLine();
        try {
            precio = Double.parseDouble(precioStr);
            if (precio < 0) {
                System.out.println("El precio no puede ser negativo.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Precio inválido. Debe ser un número.");
            return;
        }
        videojuegos.add(new Videojuego(nextId++, nombre, precio));
        System.out.println("Videojuego creado exitosamente.");
    }

    /**
     * Permite editar los datos de un videojuego existente.
     * @param scanner Scanner para leer entradas del usuario.
     */
    public void editarVideojuego(Scanner scanner) {
        System.out.print("ID del videojuego a editar: ");
        int id;
        String idStr = scanner.nextLine();
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            System.out.println("ID inválido. Debe ser un número.");
            return;
        }
        Videojuego v = buscarVideojuego(id);
        if (v == null) {
            System.out.println("Videojuego no encontrado.");
            return;
        }
        System.out.print("Nuevo nombre (actual: " + v.getNombre() + "): ");
        String nuevoNombre = scanner.nextLine();
        if (!nuevoNombre.isEmpty()) v.setNombre(nuevoNombre);
        System.out.print("Nuevo precio: ");
        String nuevoPrecioStr = scanner.nextLine();
        if (!nuevoPrecioStr.isEmpty()) {
            try {
                double nuevoPrecio = Double.parseDouble(nuevoPrecioStr);
                if (nuevoPrecio < 0) {
                    System.out.println("El precio no puede ser negativo.");
                } else {
                    v.setPrecio(nuevoPrecio);
                }
            } catch (NumberFormatException e) {
                System.out.println("Precio inválido. Debe ser un número.");
            }
        }
        System.out.println("Videojuego actualizado.");
    }

    /**
     * Elimina un videojuego del sistema.
     * @param scanner Scanner para leer entradas del usuario.
     */
    public void eliminarVideojuego(Scanner scanner) {
        System.out.print("ID del videojuego a eliminar: ");
        int id;
        String idStr = scanner.nextLine();
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            System.out.println("ID inválido. Debe ser un número.");
            return;
        }
        Videojuego v = buscarVideojuego(id);
        if (v == null) {
            System.out.println("Videojuego no encontrado.");
            return;
        }
        videojuegos.remove(v);
        System.out.println("Videojuego eliminado.");
    }

    /**
     * Busca un videojuego por su ID.
     * @param id ID del videojuego a buscar.
     * @return Instancia de Videojuego si existe, null si no se encuentra.
     */
    public Videojuego buscarVideojuego(int id) {
        for (Videojuego v : videojuegos) {
            if (v.getId() == id) return v;
        }
        return null;
    }
}
