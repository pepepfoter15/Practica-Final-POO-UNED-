import java.util.ArrayList;

/**
 * Clase que representa a un trabajador de mantenimiento del sistema de movilidad.
 * 
 * Hereda de {@code Trabajador} y se encarga de recoger vehículos averiados o con batería baja,
 * recargarlos, y devolverlos a una base disponible.
 * 
 * Gestiona dos listas específicas:
 * - Vehículos recogidos.
 * - Vehículos en proceso de recarga.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public class Mantenimiento extends Trabajador {

    private ArrayList<Vehiculo> listaRecogidas;
    private ArrayList<Vehiculo> listaRecargas;
    private Movilidad sistema;

    // ---------------- Constructor ----------------
    /**
     * Crea un nuevo trabajador de mantenimiento con acceso al sistema.
     * 
     * @param nombre Nombre del trabajador.
     * @param dni DNI del trabajador.
     * @param correo Correo electrónico.
     * @param telefono Número de teléfono.
     * @param sistema Referencia al sistema de movilidad.
     */
    public Mantenimiento(String nombre, String dni, String correo, String telefono, Movilidad sistema) {
        super(nombre, dni, correo, telefono);
        this.listaRecogidas = new ArrayList<>();
        this.listaRecargas = new ArrayList<>();
        this.sistema = sistema;
    }

    // ---------------- Gestión de bases ----------------

    /** Devuelve las bases disponibles donde se pueden devolver vehículos. */
    public ArrayList<Base> getBasesDisponibles() {
        return sistema.getBasesDisponibles();
    }

    /** Busca una base por su nombre dentro de las disponibles. */
    public Base getBasePorNombre(String nombre) {
        for (Base b : getBasesDisponibles()) {
            if (b.getNombre().equalsIgnoreCase(nombre)) {
                return b;
            }
        }
        return null;
    }

    // ---------------- Gestión de recogidas ----------------

    /** Devuelve la lista de vehículos recogidos por mantenimiento. */
    public ArrayList<Vehiculo> getListaRecogidas() {
        return listaRecogidas;
    }

    /** Añade un vehículo a la lista de recogidas. */
    public void añadirRecogida(Vehiculo vehiculo) {
        listaRecogidas.add(vehiculo);
    }

    /** Elimina un vehículo de la lista de recogidas. */
    public void eliminarRecogida(Vehiculo vehiculo) {
        listaRecogidas.remove(vehiculo);
    }

    // ---------------- Gestión de recargas ----------------

    /** Devuelve la lista de vehículos en proceso de recarga. */
    public ArrayList<Vehiculo> getListaRecargas() {
        return listaRecargas;
    }

    /** Añade un vehículo a la lista de recargas. */
    public void añadirRecarga(Vehiculo vehiculo) {
        listaRecargas.add(vehiculo);
    }

    /** Elimina un vehículo de la lista de recargas. */
    public void eliminarRecarga(Vehiculo vehiculo) {
        listaRecargas.remove(vehiculo);
    }

    // ---------------- Asistencia y búsqueda ----------------

    /** Busca un vehículo asignado al trabajador por su ID. */
    public Vehiculo buscarVehiculoAsignadoPorId(String id) {
        for (Vehiculo v : getVehiculosAsignados()) {
            if (v.getIdentificador().equalsIgnoreCase(id)) {
                return v;
            }
        }
        return null;
    }

    /** Elimina un vehículo de la lista de asignados. */
    public void eliminarVehiculoAsignado(Vehiculo v) {
        getVehiculosAsignados().remove(v);
    }

    // ---------------- Representación textual ----------------

    /**
     * Devuelve una descripción textual del trabajador de mantenimiento,
     * incluyendo número de vehículos en recogida y recarga.
     */
    @Override
    public String toString() {
        return super.toString() +
               ", Recogidas: " + listaRecogidas.size() +
               ", Recargas: " + listaRecargas.size();
    }
}
