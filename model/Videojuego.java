package model;

/**
 * Modelo de videojuego.
 * <p>
 * Representa un videojuego disponible en la tienda, con id, nombre y precio.
 */
public class Videojuego {
    private int id;
    private String nombre;
    private double precio;


    /**
     * Constructor de Videojuego.
     * @param id Identificador único del videojuego.
     * @param nombre Nombre del videojuego.
     * @param precio Precio del videojuego.
     */
    public Videojuego(int id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }


    /**
     * Obtiene el identificador del videojuego.
     * @return ID del videojuego.
     */
    public int getId() { return id; }

    /**
     * Obtiene el nombre del videojuego.
     * @return Nombre del videojuego.
     */
    public String getNombre() { return nombre; }

    /**
     * Obtiene el precio del videojuego.
     * @return Precio del videojuego.
     */
    public double getPrecio() { return precio; }


    /**
     * Establece el nombre del videojuego.
     * @param nombre Nuevo nombre.
     */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /**
     * Establece el precio del videojuego.
     * @param precio Nuevo precio.
     */
    public void setPrecio(double precio) { this.precio = precio; }


    /**
     * Representación en texto del videojuego.
     * @return Cadena con los datos del videojuego.
     */
    @Override
    public String toString() {
        return "Videojuego{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}';
    }
}
