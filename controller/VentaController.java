package controller;

import model.Venta;
import model.Usuario;
import model.Videojuego;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Controlador para gestión de ventas.
 * <p>
 * Permite realizar ventas, mostrar historial general y por usuario.
 */
public class VentaController {
    private ArrayList<Venta> ventas = new ArrayList<>();

    /**
     * Realiza una venta de un videojuego para el usuario actual.
     * Descuenta dinero al cliente y suma al administrador.
     * @param scanner Scanner para leer entradas del usuario.
     * @param usuario Usuario que realiza la compra.
     * @param videojuegoController Controlador de videojuegos.
     * @param usuarioController Controlador de usuarios (para buscar admin).
     */
    public void realizarVenta(Scanner scanner, Usuario usuario, VideojuegoController videojuegoController, UsuarioController usuarioController) {
        videojuegoController.listarVideojuegos();
        System.out.print("ID del videojuego a comprar: ");
        int id;
        String idStr = scanner.nextLine();
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            System.out.println("ID inválido. Debe ser un número.");
            return;
        }
        Videojuego v = videojuegoController.buscarVideojuego(id);
        if (v == null) {
            System.out.println("Videojuego no encontrado. Verifica el ID ingresado.");
            return;
        }
        // Verificar si el usuario tiene suficiente dinero
        if (usuario.getDinero() < v.getPrecio()) {
            System.out.println("No tienes suficiente dinero para comprar este videojuego. Dinero disponible: " + usuario.getDinero() + ", precio: " + v.getPrecio());
            return;
        }
        // Buscar el admin real
        Usuario admin = usuarioController.buscarUsuario("admin");
        if (admin == null) {
            System.out.println("No se encontró el usuario administrador.");
            return;
        }
        // Realizar la transacción
        usuario.setDinero(usuario.getDinero() - v.getPrecio());
        admin.setDinero(admin.getDinero() + v.getPrecio());
        ventas.add(new Venta(usuario.getNombre(), v.getNombre(), v.getPrecio()));
        System.out.println("Compra realizada exitosamente. Dinero restante: " + usuario.getDinero());
        System.out.println("Dinero del administrador: " + admin.getDinero());
    }

    /**
     * Muestra el historial completo de ventas realizadas en el sistema.
     */
    public void mostrarHistorial() {
        System.out.println("\nHistorial de ventas:");
        for (Venta venta : ventas) {
            System.out.println(venta);
        }
    }

    /**
     * Muestra el historial de compras realizadas por un usuario específico.
     * @param usuario Usuario del cual se desea ver el historial.
     */
    public void mostrarHistorialUsuario(Usuario usuario) {
        System.out.println("\nTus compras:");
        for (Venta venta : ventas) {
            if (venta.getUsuario().equals(usuario.getNombre())) {
                System.out.println(venta);
            }
        }
    }
}
