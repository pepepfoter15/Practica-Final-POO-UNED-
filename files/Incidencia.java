import java.time.LocalDateTime;

/**
 * Clase que representa una incidencia reportada por un usuario
 * sobre un elemento del sistema (puede ser un vehículo o una base).
 * 
 * Cada incidencia incluye una descripción, una fecha de reporte,
 * el tipo de incidencia (por ejemplo: "Avería", "Batería baja") y 
 * un posible trabajador asignado para su resolución.
 * 
 * Esta clase unifica las incidencias anteriores como IncidenciaBateria y IncidenciaAveria.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public class Incidencia {

    private Object elementoAfectado;
    private Usuario usuarioReportador;
    private String descripcion;
    private LocalDateTime fecha;
    private Trabajador asignadoA;
    private String tipo;

    // ---------------- Constructor ----------------

    /**
     * Crea una nueva incidencia sobre un vehículo o base del sistema.
     * 
     * @param elementoAfectado Elemento que presenta el problema (vehículo o base).
     * @param usuarioReportador Usuario que detectó y reportó la incidencia.
     * @param descripcion Texto que describe la naturaleza del problema.
     * @param tipo Tipo de incidencia ("Avería", "Batería baja", etc.).
     */
    public Incidencia(Object elementoAfectado, Usuario usuarioReportador, String descripcion, String tipo) {
        this.elementoAfectado = elementoAfectado;
        this.usuarioReportador = usuarioReportador;
        this.descripcion = descripcion;
        this.fecha = LocalDateTime.now();
        this.tipo = tipo;
    }

    // ---------------- Getters ----------------

    /** Devuelve el elemento del sistema que está afectado por la incidencia. */
    public Object getElementoAfectado() {
        return elementoAfectado;
    }

    /** Devuelve el usuario que reportó la incidencia. */
    public Usuario getUsuarioReportador() {
        return usuarioReportador;
    }

    /** Devuelve la descripción de la incidencia. */
    public String getDescripcion() {
        return descripcion;
    }

    /** Devuelve la fecha en la que se registró la incidencia. */
    public LocalDateTime getFecha() {
        return fecha;
    }

    /** Devuelve el tipo de incidencia (por ejemplo, "Avería", "Batería baja"). */
    public String getTipo() {
        return tipo;
    }

    // ---------------- Asignación ----------------

    /**
     * Permite asignar la resolución de esta incidencia a un trabajador.
     * 
     * @param trabajador Trabajador que se encargará de resolver el problema.
     */
    public void asignarA(Trabajador trabajador) {
        this.asignadoA = trabajador;
    }

    /** Devuelve el trabajador al que se le ha asignado la incidencia. */
    public Trabajador getAsignadoA() {
        return asignadoA;
    }
    
     // ---------------- Representación textual ----------------

    /**
     * Devuelve una descripción completa de la incidencia, con su tipo,
     * el identificador del elemento afectado, el nombre del usuario que la reportó,
     * la fecha y la descripción.
     */
    @Override
    public String toString() {
        String identificador = "Desconocido";

        if (elementoAfectado instanceof Vehiculo) {
            identificador = ((Vehiculo) elementoAfectado).getIdentificador();
        } else if (elementoAfectado instanceof Base) {
            identificador = ((Base) elementoAfectado).getNombre();
        }

        return "[Incidencia: " + tipo + "] Elemento: " + identificador +
               ", Reportado por: " + usuarioReportador.getNombre() +
               ", Fecha: " + fecha +
               ", Detalle: " + descripcion;
    }
}
