import java.util.ArrayList;

/**
 * Clase abstracta que representa a un trabajador del sistema de movilidad.
 * 
 * Hereda de {@code Persona} y añade una lista de vehículos asignados, que el trabajador
 * puede gestionar según su rol (mecánico, mantenimiento o administrador).
 * 
 * Esta clase debe ser extendida por {@code Mecanico}, {@code Mantenimiento} o {@code Administrador}.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public abstract class Trabajador extends Persona {

    private ArrayList<Vehiculo> vehiculosAsignados;

    // ---------------- Constructor ----------------
    /**
     * Crea un nuevo trabajador con sus datos personales.
     * 
     * @param nombre Nombre del trabajador.
     * @param dni DNI del trabajador.
     * @param correo Correo electrónico.
     * @param telefono Número de teléfono.
     */
    public Trabajador(String nombre, String dni, String correo, String telefono) {
        super(nombre, dni, correo, telefono);
        this.vehiculosAsignados = new ArrayList<>();
    }

    // ---------------- Gestión de vehículos asignados ----------------

    /**
     * Devuelve la lista de vehículos actualmente asignados al trabajador.
     * 
     * @return lista de vehículos.
     */
    public ArrayList<Vehiculo> getVehiculosAsignados() {
        return vehiculosAsignados;
    }

    /**
     * Asigna un nuevo vehículo al trabajador para su gestión.
     * 
     * @param vehiculo Vehículo que se desea asignar.
     */
    public void asignarVehiculo(Vehiculo vehiculo) {
        vehiculosAsignados.add(vehiculo);
    }

    /**
     * Elimina un vehículo de la lista asignada al trabajador.
     * 
     * @param vehiculo Vehículo que se desea desasignar.
     */
    public void desasignarVehiculo(Vehiculo vehiculo) {
        vehiculosAsignados.remove(vehiculo);
    }

    // ---------------- Representación textual ----------------

    /**
     * Devuelve una representación textual del trabajador,
     * incluyendo sus datos personales y número de vehículos asignados.
     * 
     * @return descripción del trabajador.
     */
    @Override
    public String toString() {
        return super.toString() + ", Vehículos asignados: " + vehiculosAsignados.size();
    }
}
