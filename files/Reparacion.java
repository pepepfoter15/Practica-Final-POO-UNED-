import java.time.LocalDateTime;

/**
 * Clase que representa una reparación realizada por un mecánico
 * sobre un vehículo o una base del sistema.
 * 
 * Guarda información sobre el elemento reparado, el técnico que
 * la realiza, el coste de la intervención y la fecha exacta.
 * 
 * Esta clase se utiliza para registrar el historial de reparaciones
 * y generar estadísticas por parte del administrador.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public class Reparacion {

    private Object elemento;  // Puede ser Vehiculo o Base
    private Mecanico mecanico;
    private double coste;
    private LocalDateTime fecha;

    // ---------------- Constructor ----------------

    /**
     * Crea una nueva reparación con todos los datos necesarios.
     * 
     * @param elemento Elemento reparado (vehículo o base).
     * @param mecanico Mecánico responsable de la intervención.
     * @param coste Coste total de la reparación en euros.
     * @param fecha Fecha y hora en la que se realiza la reparación.
     */
    public Reparacion(Object elemento, Mecanico mecanico, double coste, LocalDateTime fecha) {
        this.elemento = elemento;
        this.mecanico = mecanico;
        this.coste = coste;
        this.fecha = fecha;
    }

    /** Nos permite obtener el elemento reparado (vehículo o base). */
    public Object getElemento() {
        return elemento;
    }

    /** Nos permite consultar el mecánico que realizó la reparación. */
    public Mecanico getMecanico() {
        return mecanico;
    }

    /** Nos indica el coste total de la reparación. */
    public double getCoste() {
        return coste;
    }

    /** Nos devuelve la fecha en la que se realizó la reparación. */
    public LocalDateTime getFecha() {
        return fecha;
    }

    /**
     * Devuelve una descripción textual de la reparación realizada,
     * incluyendo el nombre del mecánico, el coste y la fecha.
     * 
     * Si el elemento reparado es un vehículo, se muestra su ID.
     * Si es una base, se muestra su nombre.
     */
    @Override
    public String toString() {
        String identificador = "Desconocido";

        if (elemento instanceof Vehiculo) {
            identificador = ((Vehiculo) elemento).getIdentificador();
        } else if (elemento instanceof Base) {
            identificador = ((Base) elemento).getNombre();
        }

        return "[Reparación] Elemento: " + identificador +
               ", Mecánico: " + mecanico.getNombre() +
               ", Coste: " + coste + "€, Fecha: " + fecha;
    }
}
