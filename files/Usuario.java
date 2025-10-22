import java.util.ArrayList;
import java.time.LocalDateTime;

/**
 * Clase abstracta que representa a un usuario del sistema de movilidad.
 * 
 * Hereda de {@code Persona} e incluye atributos relacionados con el uso del sistema,
 * como el saldo disponible, historial de viajes y el estado premium.
 * 
 * Esta clase debe ser extendida por {@code UsuarioEstandar} o {@code UsuarioPremium}.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public class Usuario extends Persona {

    private double saldo;
    private ArrayList<Viaje> historialViajes;
    private boolean premium;
    private LocalDateTime fechaAlta;

    // ---------------- Constructor ----------------

    /**
     * Crea un nuevo usuario del sistema, ya sea estándar o premium.
     * 
     * @param nombre Nombre del usuario.
     * @param dni DNI del usuario.
     * @param correo Correo electrónico.
     * @param telefono Teléfono móvil.
     * @param saldo Saldo inicial.
     * @param premium true si es usuario premium, false si es estándar.
     */
    public Usuario(String nombre, String dni, String correo, String telefono, double saldo, boolean premium) {
        super(nombre, dni, correo, telefono);
        this.saldo = saldo;
        this.premium = premium;
        this.historialViajes = new ArrayList<>();
        this.fechaAlta = LocalDateTime.now();
    }

    // ---------------- Getters y Setters ----------------

    /** Devuelve el saldo disponible del usuario. */
    public double getSaldo() {
        return saldo;
    }

    /** Modifica el saldo actual del usuario. */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /** Devuelve si el usuario tiene estado premium. */
    public boolean isPremium() {
        return premium;
    }

    /** Permite establecer si el usuario es premium o no. */
    public void setPremium(boolean premium) {
        this.premium = premium;
    }

    /** Devuelve la lista de viajes realizados por el usuario. */
    public ArrayList<Viaje> getHistorialViajes() {
        return historialViajes;
    }

    /** Añade un viaje al historial del usuario. */
    public void agregarViaje(Viaje viaje) {
        historialViajes.add(viaje);
    }

    /** Devuelve la fecha en que el usuario fue dado de alta. */
    public LocalDateTime getFechaAlta() {
        return fechaAlta;   
    }

    // ---------------- Representación textual ----------------

    /**
     * Devuelve una descripción del usuario, incluyendo tipo, saldo y número de viajes.
     */
    @Override
    public String toString() {
        String tipo = premium ? "Premium" : "Estándar";
        return super.toString() + ", Tipo: " + tipo + ", Saldo: " + saldo + "€, Viajes: " + historialViajes.size();
    }
}
