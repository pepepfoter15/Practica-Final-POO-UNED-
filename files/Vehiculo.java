import java.time.LocalDateTime;

/**
 * Clase abstracta que representa un vehículo del sistema de movilidad.
 * 
 * Es la superclase común de bicicletas, patinetes y motos (pequeñas y grandes).
 * Almacena toda la información necesaria para gestionar el estado, batería,
 * localización, uso actual, reserva y averías del vehículo.
 * 
 * Implementa:
 * - Localizable: para definir su posición en el plano.
 * - Reservable: permite reservarlo temporalmente por un usuario.
 * - Mantenible: permite gestionar su estado de avería.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public abstract class Vehiculo implements Localizable, Reservable, Mantenible {

    private String id;
    private double bateria;
    private boolean averiado;
    private boolean reservado;
    private LocalDateTime inicioAlquiler;
    private Usuario usuarioActual;
    private Coordenada localizacionActual;
    private Usuario usuarioReserva;
    private LocalDateTime horaReserva;

    // ---------------- Constructor ----------------

    /**
     * Crea un nuevo vehículo con su ID, batería inicial y localización.
     * 
     * @param id Identificador único del vehículo.
     * @param bateria Porcentaje de batería (0.0 a 100.0).
     * @param localizacion Coordenada inicial donde se encuentra el vehículo.
     */
    public Vehiculo(String id, double bateria, Coordenada localizacion) {
        this.id = id;
        this.bateria = bateria;
        this.averiado = false;
        this.reservado = false;
        this.inicioAlquiler = null;
        this.usuarioActual = null;
        this.usuarioReserva = null;
        this.horaReserva = null;
        this.localizacionActual = localizacion;
    }

    // ---------------- Implementación de Localizable ----------------

    /** Devuelve la coordenada actual del vehículo. */
    @Override
    public Coordenada getLocalizacionActual() {
        return localizacionActual;
    }

    /** Asigna una nueva coordenada al vehículo. */
    @Override
    public void setLocalizacionActual(Coordenada localizacionActual) {
        this.localizacionActual = localizacionActual;
    }

    // ---------------- Implementación de Mantenible ----------------

    /** Indica si el vehículo está averiado. */
    @Override
    public boolean isAveriado() {
        return averiado;
    }

    /** Permite marcar el vehículo como averiado o reparado. */
    @Override
    public void setAveriado(boolean averiado) {
        this.averiado = averiado;
    }

    // ---------------- Implementación de Reservable ----------------

    /** 
     * Indica si el vehículo está reservado y no ha caducado la reserva.
     * Si han pasado más de 20 minutos, se libera automáticamente.
     */
    @Override
    public boolean isReservado() {
        if (reservado && horaReserva != null && LocalDateTime.now().isAfter(horaReserva.plusMinutes(20))) {
            reservado = false;
            usuarioReserva = null;
            horaReserva = null;
        }
        return reservado;
    }

    /** Marca el vehículo como reservado o no reservado. */
    @Override
    public void setReservado(boolean reservado) {
        this.reservado = reservado;
    }

    /** Devuelve el usuario que ha reservado el vehículo. */
    @Override
    public Usuario getUsuarioReserva() {
        return usuarioReserva;
    }

    /** Asigna un usuario como reservador del vehículo. */
    @Override
    public void setUsuarioReserva(Usuario usuarioReserva) {
        this.usuarioReserva = usuarioReserva;
    }

    /** Devuelve la hora en la que se realizó la reserva. */
    @Override
    public LocalDateTime getHoraReserva() {
        return horaReserva;
    }

    /** Asigna la hora de reserva del vehículo. */
    @Override
    public void setHoraReserva(LocalDateTime horaReserva) {
        this.horaReserva = horaReserva;
    }

    // ---------------- Getters y Setters generales ----------------
    
    /** Devuelve el identificador del vehículo. */
    public String getIdentificador() {
        return id;
    }

    /** Devuelve el nivel actual de batería del vehículo. */
    public double getBateria() {
        return bateria;
    }

    /** Actualiza el nivel de batería del vehículo. */
    public void setBateria(double bateria) {
        this.bateria = bateria;
    }

    /** Devuelve la hora de inicio del alquiler (si está en uso). */
    public LocalDateTime getInicioAlquiler() {
        return inicioAlquiler;
    }

    /** Asigna la hora en la que se ha iniciado el alquiler. */
    public void setInicioAlquiler(LocalDateTime inicioAlquiler) {
        this.inicioAlquiler = inicioAlquiler;
    }

    /** Devuelve el usuario que está utilizando actualmente el vehículo. */
    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    /** Asigna el usuario que actualmente está usando el vehículo. */
    public void setUsuarioActual(Usuario usuarioActual) {
        this.usuarioActual = usuarioActual;
    }

    // ---------------- Lógica funcional ----------------

    /**
     * Indica si el vehículo está operativo (no averiado y con batería).
     * 
     * @return true si puede usarse, false si no.
     */
    public boolean estaOperativo() {
        return !this.averiado && this.bateria > 0.0;
    }

    /**
     * Indica si el vehículo está disponible para un usuario concreto.
     * Tiene en cuenta:
     * - Si está averiado.
     * - Si está reservado por otro usuario.
     * - Si el nivel de batería es suficiente (según si es premium o no).
     * 
     * @param usuario Usuario que intenta usar el vehículo.
     * @return true si el vehículo está disponible para ese usuario.
     */
    public boolean estaDisponible(Usuario usuario) {
        if (this.averiado) return false;

        if (reservado) {
            if (horaReserva != null && LocalDateTime.now().isAfter(horaReserva.plusMinutes(20))) {
                this.reservado = false;
                this.usuarioReserva = null;
                this.horaReserva = null;
            } else if (usuario != usuarioReserva) {
                return false;
            }
        }

        if (usuario instanceof UsuarioPremium) {
            return this.bateria >= 10.0;
        } else {
            return this.bateria >= 20.0;
        }
    }

    /**
     * Verifica si la reserva ha caducado y la libera si han pasado más de 20 minutos.
     */
    public void actualizarReserva() {
        if (reservado && horaReserva != null) {
            long minutosPasados = java.time.Duration.between(horaReserva, LocalDateTime.now()).toMinutes();
            if (minutosPasados >= 20) {
                this.reservado = false;
                this.usuarioReserva = null;
                this.horaReserva = null;
            }
        }
    }

    /**
     * Devuelve una cadena que indica si el vehículo está reservado o no.
     * Si está reservado, muestra el tiempo restante.
     */
    public String getEstadoReserva() {
        actualizarReserva();
        if (reservado && horaReserva != null) {
            long minutosPasados = java.time.Duration.between(horaReserva, LocalDateTime.now()).toMinutes();
            long restantes = 20 - minutosPasados;
            if (restantes > 0) {
                return "Reservado (" + restantes + " min restantes)";
            }
        }
        return "No reservado";
    }

    // ---------------- Representación textual ----------------

    /**
     * Devuelve una descripción completa del vehículo,
     * incluyendo ID, batería, estado, estado de reserva y ubicación.
     */
    @Override
    public String toString() {
        return "[Vehículo] ID: " + id +
               ", Batería: " + bateria + "%" +
               ", Estado: " + (averiado ? "Averiado" : "Operativo") +
               ", Reserva: " + getEstadoReserva() +
               ", Ubicación: " + localizacionActual;
    }
}
