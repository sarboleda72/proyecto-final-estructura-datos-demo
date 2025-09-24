package model;

/**
 * Modelo de usuario (administrador o cliente).
 * <p>
 * Representa un usuario del sistema, con nombre, contraseña, rol y dinero disponible.
 */
public class Usuario {
    private String nombre;
    private String password;
    private String rol;
    private double dinero;

    /**
     * Constructor de Usuario.
     * @param nombre Nombre del usuario.
     * @param password Contraseña del usuario.
     * @param rol Rol del usuario (ADMIN o CLIENTE).
     */
    public Usuario(String nombre, String password, String rol) {
        this.nombre = nombre;
        this.password = password;
        this.rol = rol;
        this.dinero = 0.0;
    }


    /**
     * Obtiene el nombre del usuario.
     * @return Nombre del usuario.
     */
    public String getNombre() { return nombre; }

    /**
     * Obtiene la contraseña del usuario.
     * @return Contraseña del usuario.
     */
    public String getPassword() { return password; }

    /**
     * Obtiene el rol del usuario.
     * @return Rol del usuario (ADMIN o CLIENTE).
     */
    public String getRol() { return rol; }


    /**
     * Obtiene el dinero disponible del usuario.
     * @return Dinero disponible.
     */
    public double getDinero() { return dinero; }


    /**
     * Establece el nombre del usuario.
     * @param nombre Nuevo nombre.
     */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /**
     * Establece la contraseña del usuario.
     * @param password Nueva contraseña.
     */
    public void setPassword(String password) { this.password = password; }

    /**
     * Establece el rol del usuario.
     * @param rol Nuevo rol (ADMIN o CLIENTE).
     */
    public void setRol(String rol) { this.rol = rol; }


    /**
     * Establece el dinero disponible del usuario.
     * @param dinero Nuevo saldo de dinero.
     */
    public void setDinero(double dinero) { this.dinero = dinero; }

    /**
     * Representación en texto del usuario.
     * @return Cadena con los datos del usuario.
     */
    @Override
    public String toString() {
        return "Usuario{" +
                "nombre='" + nombre + '\'' +
                ", rol='" + rol + '\'' +
                ", dinero=" + dinero +
                '}';
    }
}
