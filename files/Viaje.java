import java.time.LocalDateTime;

/**
 * Clase que representa un viaje realizado por un usuario con un vehículo del sistema.
 * 
 * Un viaje puede realizarse entre dos bases (bicicletas y patinetes) o entre dos coordenadas (motos).
 * Guarda toda la información relacionada: vehículo utilizado, usuario, tiempo de inicio y fin, coste,
 * penalización por batería agotada y origen/destino (base o coordenada).
 * 
 * Esta clase es clave para calcular estadísticas, historial de uso y promociones a usuarios premium.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public class Viaje {

    private Usuario usuario;
    private Vehiculo vehiculo;
    private LocalDateTime inicio;
    private LocalDateTime fin;
    private double coste;
    private Base baseInicio;
    private Base baseFin;
    private Coordenada coordInicio;
    private Coordenada coordFin;
    private boolean penalizacionPorBateria;

    // ---------------- Constructores ----------------

    /**
     * Constructor para viajes realizados con bicicletas o patinetes.
     * Estos viajes siempre se realizan entre dos bases del sistema.
     * 
     * @param usuario Usuario que realiza el viaje.
     * @param vehiculo Vehículo utilizado (bicicleta o patinete).
     * @param baseInicio Base de inicio del viaje.
     * @param baseFin Base de finalización del viaje.
     * @param inicio Fecha y hora de inicio.
     * @param fin Fecha y hora de finalización.
     * @param coste Coste total del viaje.
     * @param penalizado true si se aplicó penalización por agotar batería.
     */
    public Viaje(Usuario usuario, Vehiculo vehiculo, Base baseInicio, Base baseFin,
                 LocalDateTime inicio, LocalDateTime fin, double coste, boolean penalizado) {
        this.usuario = usuario;
        this.vehiculo = vehiculo;
        this.baseInicio = baseInicio;
        this.baseFin = baseFin;
        this.coordInicio = null;
        this.coordFin = null;
        this.inicio = inicio;
        this.fin = fin;
        this.coste = coste;
        this.penalizacionPorBateria = penalizado;
    }

    /**
     * Constructor para viajes realizados con motos eléctricas.
     * Estos viajes se realizan entre dos coordenadas dentro de la ciudad.
     * 
     * @param usuario Usuario que realiza el viaje.
     * @param vehiculo Vehículo utilizado (moto).
     * @param coordInicio Coordenada de inicio del viaje.
     * @param coordFin Coordenada de finalización del viaje.
     * @param inicio Fecha y hora de inicio.
     * @param fin Fecha y hora de finalización.
     * @param coste Coste total del viaje.
     * @param penalizado true si se aplicó penalización por agotar batería.
     */
    public Viaje(Usuario usuario, Vehiculo vehiculo, Coordenada coordInicio, Coordenada coordFin,
                 LocalDateTime inicio, LocalDateTime fin, double coste, boolean penalizado) {
        this.usuario = usuario;
        this.vehiculo = vehiculo;
        this.baseInicio = null;
        this.baseFin = null;
        this.coordInicio = coordInicio;
        this.coordFin = coordFin;
        this.inicio = inicio;
        this.fin = fin;
        this.coste = coste;
        this.penalizacionPorBateria = penalizado;
    }

    // ---------------- Getters ----------------

    /** Devuelve el usuario que ha realizado el viaje. */
    public Usuario getUsuario() {
        return usuario;
    }

    /** Devuelve el vehículo que se ha utilizado en el viaje. */
    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    /** Devuelve la fecha y hora de inicio del viaje. */
    public LocalDateTime getInicio() {
        return inicio;
    }

    /** Devuelve la fecha y hora de finalización del viaje. */
    public LocalDateTime getFin() {
        return fin;
    }

    /** Devuelve el coste total del viaje. */
    public double getCoste() {
        return coste;
    }

    /** Devuelve la base de inicio del viaje (si es viaje entre bases). */
    public Base getBaseInicio() {
        return baseInicio;
    }

    /** Devuelve la base de fin del viaje (si es viaje entre bases). */
    public Base getBaseFin() {
        return baseFin;
    }

    /** Devuelve la coordenada de inicio del viaje (si es viaje con moto). */
    public Coordenada getCoordInicio() {
        return coordInicio;
    }

    /** Devuelve la coordenada de fin del viaje (si es viaje con moto). */
    public Coordenada getCoordFin() {
        return coordFin;
    }

    // ---------------- Representación textual ----------------

    /**
     * Devuelve una representación textual del viaje con información relevante.
     * Muestra el tipo de trayecto, usuario, vehículo, origen, destino, fechas y penalización si aplica.
     */
    @Override
    public String toString() {
        String tipoTrayecto = (baseInicio != null) ? "Base → Base" : "Coordenada → Coordenada";
        String origen = (baseInicio != null) ? baseInicio.getNombre() : coordInicio.toString();
        String destino = (baseFin != null) ? baseFin.getNombre() : coordFin.toString();

        return "[Viaje] Usuario: " + usuario.getNombre() + 
               ", Vehículo: " + vehiculo.getIdentificador() +
               ", Tipo: " + tipoTrayecto +
               ", Desde: " + origen +
               ", Hasta: " + destino +
               ", Inicio: " + inicio +
               ", Fin: " + fin +
               ", Coste: " + coste + "€";
    }
}
