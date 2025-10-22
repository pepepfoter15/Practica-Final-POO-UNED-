import java.util.ArrayList;
import java.util.HashMap;

/**
 * Clase que representa a un administrador del sistema de movilidad.
 * 
 * Hereda de {@code Trabajador} y se encarga de la gestión general del sistema:
 * usuarios, vehículos, bases, tarifas y descuentos para usuarios premium.
 * 
 * Tiene autoridad para registrar nuevos usuarios, establecer tarifas y gestionar la infraestructura.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public class Administrador extends Trabajador {

    private ArrayList<Usuario> usuariosSistema;
    private ArrayList<Vehiculo> flotaVehiculos;
    private ArrayList<Base> bases;
    private HashMap<Class<? extends Vehiculo>, Double> tarifas;
    private HashMap<Class<? extends Vehiculo>, Double> descuentosPremium;

    // ---------------- Constructor ----------------
    /**
     * Crea un nuevo administrador con sus datos personales.
     * 
     * @param nombre Nombre del administrador.
     * @param dni DNI.
     * @param correo Correo electrónico.
     * @param telefono Teléfono móvil.
     */
    public Administrador(String nombre, String dni, String correo, String telefono) {
        super(nombre, dni, correo, telefono);
        this.usuariosSistema = new ArrayList<>();
        this.flotaVehiculos = new ArrayList<>();
        this.bases = new ArrayList<>();
        this.tarifas = new HashMap<>();
        this.descuentosPremium = new HashMap<>();
    }

    // ---------------- Gestión de usuarios ----------------
    
    /** Añade un nuevo usuario al sistema. */
    public void añadirUsuario(Usuario usuario) {
        usuariosSistema.add(usuario);
    }

    /** Elimina un usuario del sistema. */
    public void eliminarUsuario(Usuario usuario) {
        usuariosSistema.remove(usuario);
    }

    // ---------------- Gestión de vehículos ----------------

    /** Añade un vehículo nuevo a la flota. */
    public void añadirVehiculo(Vehiculo vehiculo) {
        flotaVehiculos.add(vehiculo);
    }

    /** Elimina un vehículo de la flota. */
    public void eliminarVehiculo(Vehiculo vehiculo) {
        flotaVehiculos.remove(vehiculo);
    }

    // ---------------- Gestión de bases ----------------
    
    /** Devuelve la lista de bases gestionadas. */
    public ArrayList<Base> getBases() {
        return bases;
    }

    /** Añade una nueva base. */
    public void añadirBase(Base base) {
        bases.add(base);
    }

    /** Elimina una base existente. */
    public void eliminarBase(Base base) {
        bases.remove(base);
    }

    // ---------------- Tarifas y descuentos ----------------

    /** Establece la tarifa base por tipo de vehículo. */
    public void establecerTarifa(Class<? extends Vehiculo> tipo, double tarifa) {
        tarifas.put(tipo, tarifa);
    }

    /** Obtiene la tarifa por tipo de vehículo. */
    public double obtenerTarifa(Class<? extends Vehiculo> tipo) {
        return tarifas.getOrDefault(tipo, 0.0);
    }

    /** Establece el descuento para usuarios premium según tipo de vehículo. */
    public void establecerDescuento(Class<? extends Vehiculo> tipo, double descuento) {
        descuentosPremium.put(tipo, descuento);
    }

    /** Obtiene el descuento aplicado a usuarios premium. */
    public double obtenerDescuento(Class<? extends Vehiculo> tipo) {
        return descuentosPremium.getOrDefault(tipo, 0.0);
    }

    // ---------------- Representación textual ----------------

    /**
     * Devuelve una descripción textual del administrador,
     * incluyendo el número de usuarios, vehículos y bases gestionados.
     */
    @Override
    public String toString() {
        return super.toString() +
               ", Usuarios: " + usuariosSistema.size() +
               ", Vehículos: " + flotaVehiculos.size() +
               ", Bases: " + bases.size();
    }
}
