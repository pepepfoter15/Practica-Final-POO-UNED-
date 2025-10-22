import java.util.ArrayList;

/**
 * Clase que representa a un mecánico del sistema de movilidad.
 * 
 * Hereda de {@code Trabajador} y se encarga de reparar vehículos y bases averiadas.
 * 
 * Registra todas las intervenciones realizadas mediante objetos de tipo {@code Reparacion}.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public class Mecanico extends Trabajador {

    private ArrayList<Reparacion> reparacionesRealizadas;
    private ArrayList<Base> basesAsignadas = new ArrayList<>();
    
    // ---------------- Constructor ----------------
    /**
     * Crea un nuevo mecánico con su información personal.
     * 
     * @param nombre Nombre del mecánico.
     * @param dni DNI del mecánico.
     * @param correo Correo electrónico.
     * @param telefono Teléfono del mecánico.
     */
    public Mecanico(String nombre, String dni, String correo, String telefono) {
        super(nombre, dni, correo, telefono);
        this.reparacionesRealizadas = new ArrayList<>();
    }

    /** Devuelve la lista de reparaciones realizadas por el mecánico. */
    public ArrayList<Reparacion> getReparacionesRealizadas() {
        return reparacionesRealizadas;
    }

    /** Devuelve la lista de bases asignadas al mecánico. */
    public ArrayList<Base> getBasesAsignadas() {
        return basesAsignadas;
    }

    /** Asigna una nueva base al mecánico. */
    public void asignarBase(Base base) {
        basesAsignadas.add(base);
    }

    /** Añade una reparación realizada a su historial. */
    public void registrarReparacion(Reparacion reparacion) {
        reparacionesRealizadas.add(reparacion);
    }

    /** Devuelve el número total de reparaciones realizadas. */
    public int getTotalReparaciones() {
        return reparacionesRealizadas.size();
    }

    /** Devuelve el coste total acumulado de las reparaciones. */
    public double getCosteTotalReparaciones() {
        double total = 0.0;
        for (Reparacion r : reparacionesRealizadas) {
            total += r.getCoste();
        }
        return total;
    }

    /**
     * Devuelve una descripción textual del mecánico,
     * incluyendo número y coste total de reparaciones.
     */
    @Override
    public String toString() {
        return super.toString() +
               ", Reparaciones: " + reparacionesRealizadas.size() +
               ", Coste total: " + getCosteTotalReparaciones() + "€";
    }
}
