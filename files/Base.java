import java.util.List;
import java.util.ArrayList;

/**
 * Clase que representa una base o estación de aparcamiento del sistema de movilidad.
 * 
 * Cada base tiene una ubicación concreta (coordenada), un nombre, una capacidad máxima
 * y puede almacenar patinetes y bicicletas, pero no motos.
 * 
 * Además, las bases pueden estar averiadas, lo que impide su uso. Esta clase también
 * ofrece métodos para aparcar y retirar vehículos, así como consultar su estado.
 * 
 * Implementa las interfaces {@code Localizable} y {@code Mantenible} para permitir
 * su uso genérico en cálculos espaciales y control de averías.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public class Base implements Localizable, Mantenible {

    private String nombre;
    private int capacidad;
    private boolean averiada;
    private Coordenada ubicacion;
    private ArrayList<Vehiculo> vehiculosAparcados;

    // ---------------- Constructor ----------------

    /**
     * Constructor de Base.
     * 
     * @param nombre Nombre de la base.
     * @param capacidad Número máximo de vehículos que puede alojar.
     * @param ubicacion Coordenada de la base en el plano de la ciudad.
     */
    public Base(String nombre, int capacidad, Coordenada ubicacion) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.averiada = false;
        this.ubicacion = ubicacion;
        this.vehiculosAparcados = new ArrayList<>();
    }

    // ---------------- Implementación de Localizable ----------------

    /** Devuelve la coordenada en la que se encuentra esta base. */
    @Override
    public Coordenada getLocalizacionActual() {
        return ubicacion;
    }

    /** Cambia la ubicación de la base. */
    @Override
    public void setLocalizacionActual(Coordenada coordenada) {
        this.ubicacion = coordenada;
    }

    // ---------------- Implementación de Mantenible ----------------

    /** Indica si la base está averiada o no. */
    @Override
    public boolean isAveriado() {
        return averiada;
    }

    /** Permite marcar la base como averiada o reparada. */
    @Override
    public void setAveriado(boolean averiada) {
        this.averiada = averiada;
    }

    // ---------------- Getters ----------------

    /** Devuelve el nombre o identificador de la base. */
    public String getIdentificador() {
        return nombre;
    }

    /** Devuelve el nombre de la base. */
    public String getNombre() {
        return nombre;
    }

    /** Devuelve la capacidad máxima de la base. */
    public int getCapacidad() {
        return capacidad;
    }

    /** Devuelve el número de vehículos actualmente aparcados en la base. */
    public int getOcupacion() {
        return vehiculosAparcados.size();
    }

    /** Devuelve la ubicación de la base. */
    public Coordenada getUbicacion() {
        return ubicacion;
    }

    /** Devuelve una copia de los vehículos actualmente aparcados en la base. */
    public List<Vehiculo> getVehiculosAparcados() {
        return new ArrayList<>(vehiculosAparcados);
    }

    // ---------------- Funcionalidad de lógica ----------------

    /** 
     * Indica si hay espacio libre para aparcar en la base 
     * y si no está averiada.
     */
    public boolean hayHueco() {
        return getOcupacion() < capacidad && !averiada;
    }

    /**
     * Intenta aparcar un vehículo en la base.
     * 
     * No se permite aparcar motos. Si hay hueco, se añade el vehículo a la base.
     * 
     * @param vehiculo Vehículo a aparcar.
     * @return true si se ha podido aparcar, false en caso contrario.
     */
    public boolean aparcarVehiculo(Vehiculo vehiculo) {
        if (vehiculo instanceof Moto) {
            System.out.println("Error: No se pueden aparcar motos en bases.");
            return false;
        }
        if (hayHueco()) {
            vehiculosAparcados.add(vehiculo);
            return true;
        }
        return false;
    }

    /**
     * Retira un vehículo de la base si se encuentra aparcado.
     * 
     * @param vehiculo Vehículo que se desea retirar.
     * @return true si el vehículo se retiró correctamente, false si no estaba presente.
     */
    public boolean retirarVehiculo(Vehiculo vehiculo) {
        return vehiculosAparcados.remove(vehiculo);
    }

    /**
     * Comprueba si la base contiene un vehículo con un ID determinado.
     * 
     * @param idVehiculo Identificador del vehículo a buscar.
     * @return true si está presente, false si no.
     */
    public boolean contieneVehiculo(String idVehiculo) {
        for (Vehiculo v : vehiculosAparcados) {
            if (v.getIdentificador().equals(idVehiculo)) return true;
        }
        return false;
    }

    /**
     * Busca un vehículo en la base a partir de su ID.
     * 
     * @param idVehiculo Identificador del vehículo a buscar.
     * @return El vehículo si se encuentra, o null si no está.
     */
    public Vehiculo buscarVehiculoPorId(String idVehiculo) {
        for (Vehiculo v : vehiculosAparcados) {
            if (v.getIdentificador().equals(idVehiculo)) return v;
        }
        return null;
    }

    // ---------------- Representación textual ----------------

    /**
     * Devuelve una representación en texto de la base,
     * incluyendo su nombre, capacidad, ocupación, estado y ubicación.
     */
    @Override
    public String toString() {
        return "[Base] " + nombre +
               ", Capacidad: " + capacidad +
               ", Ocupación: " + getOcupacion() +
               ", Averiada: " + averiada +
               ", Ubicación: " + ubicacion;
    }
}
