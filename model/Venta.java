package model;

import java.time.LocalDateTime;

/**
 * Modelo de venta.
 * <p>
 * Representa una venta realizada por un usuario, incluyendo videojuego, monto y fecha.
 */
public class Venta {
    private String usuario;
    private String videojuego;
    private double monto;
    private LocalDateTime fecha;


    /**
     * Constructor de Venta.
     * @param usuario Nombre del usuario que realiza la compra.
     * @param videojuego Nombre del videojuego comprado.
     * @param monto Monto de la venta.
     */
    public Venta(String usuario, String videojuego, double monto) {
        this.usuario = usuario;
        this.videojuego = videojuego;
        this.monto = monto;
        this.fecha = LocalDateTime.now();
    }


    /**
     * Obtiene el nombre del usuario que realizó la venta.
     * @return Nombre del usuario.
     */
    public String getUsuario() { return usuario; }

    /**
     * Obtiene el nombre del videojuego vendido.
     * @return Nombre del videojuego.
     */
    public String getVideojuego() { return videojuego; }

    /**
     * Obtiene el monto de la venta.
     * @return Monto de la venta.
     */
    public double getMonto() { return monto; }

    /**
     * Obtiene la fecha en que se realizó la venta.
     * @return Fecha de la venta.
     */
    public LocalDateTime getFecha() { return fecha; }


    /**
     * Representación en texto de la venta.
     * @return Cadena con los datos de la venta.
     */
    @Override
    public String toString() {
        return "Venta{" +
                "usuario='" + usuario + '\'' +
                ", videojuego='" + videojuego + '\'' +
                ", monto=" + monto +
                ", fecha=" + fecha +
                '}';
    }
}
